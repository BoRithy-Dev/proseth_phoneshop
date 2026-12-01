package com.app.proseth_phoneshop.serviceimpl;

import com.app.proseth_phoneshop.dto.ProductDTO;
import com.app.proseth_phoneshop.dto.ProductSoldDTO;
import com.app.proseth_phoneshop.dto.SaleDTO;
import com.app.proseth_phoneshop.entity.*;
import com.app.proseth_phoneshop.exception.ApiExceptions;
import com.app.proseth_phoneshop.exception.ProductAlreadyExistsException;
import com.app.proseth_phoneshop.exception.ResourceNotFoundExceptions;
import com.app.proseth_phoneshop.mapper.ProductMapstructMapper;
import com.app.proseth_phoneshop.repository.*;
import com.app.proseth_phoneshop.service.ProductService;
import com.app.proseth_phoneshop.service.SaleService;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class SaleServiceImpl implements SaleService {
    private final ProductRepository productRepository;

    private final ProductService productService;
    private final SaleRepository saleRepository;
    private final SaleDetailRepository saleDetailRepository;

//    public SaleServiceImpl(ProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }


    @Override
    public void sale(SaleDTO saleDTO) {
        saveSale(saleDTO);
    }

    private void saveSale(SaleDTO saleDTO) {

        // 1. Validation ការពារ Null Pointer Exception
        if (saleDTO.getProducts() == null || saleDTO.getProducts().isEmpty()) {
            throw new ApiExceptions(HttpStatus.BAD_REQUEST, "Products list cannot be empty");
        }
        //get all product id
        List<Long> productIds = saleDTO.getProducts().stream()
                .map(ProductSoldDTO::getProductId)
                .toList();

        Map<Long, Product> productMap = productRepository.findAllById(productIds).stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));
        for(ProductSoldDTO ps : saleDTO.getProducts()){
            Product product = productMap.get(ps.getProductId());
            if (product == null){
                throw new ApiExceptions(HttpStatus.BAD_REQUEST,"Product ID [%s] not found".formatted(ps.getProductId()));
            }
            if(ps.getNumberOfUnit()==null || ps.getNumberOfUnit()<=0){
                throw new ApiExceptions(HttpStatus.BAD_REQUEST, "Number of unit must be greater than 0".formatted(product.getName()));
            }
            if (product.getStock() < ps.getNumberOfUnit() || product.getStock() == 0) {
                throw new ApiExceptions(HttpStatus.BAD_REQUEST, "Product [%s] out of stock".formatted(product.getName()));
            }
        }
        Sale sale = new Sale();
        //when sale status set true
        sale.setActive(true);
        sale.setSoleDate(saleDTO.getSoldDate()!=null ? saleDTO.getSoldDate(): LocalDateTime.now());
        Sale saveSale = saleRepository.save(sale);
        //4. Save SaleDetails (Detail ) and Cut Stock
        /*
         problem when sale multiple cut stock but Report not increase 24-11-2026
         */
        List<SaleDetail> saleDetails =saleDTO.getProducts().stream()
                .map(ps ->{
                    Product product = productMap.get(ps.getProductId());

                    BigDecimal amount = product.getSellingPrice().multiply(BigDecimal.valueOf(ps.getNumberOfUnit()));
                    product.setStock(product.getStock() - ps.getNumberOfUnit());
                    productRepository.save(product);
                    SaleDetail saleDetail = new SaleDetail();
                    saleDetail.setAmount(amount);
                    saleDetail.setSale(saveSale);
                    saleDetail.setProduct(product);
                    saleDetail.setUnit(ps.getNumberOfUnit());
                    return saleDetail;
                }).toList();
        saleDetailRepository.saveAll(saleDetails);

    }

//13-11
@Transactional
    @Override
    public void cancelSale(Long saleId) {
        //Update sale status
        Sale sale = getById(saleId);
        if(sale.getActive() != null && !sale.getActive()){
            throw new ApiExceptions(HttpStatus.BAD_REQUEST,"This sale has been already Cancel!");
        }
        sale.setActive(false);
        saleRepository.save(sale);

        //Update stock
        List<SaleDetail> saleDetails = saleDetailRepository.findBySaleId(saleId);
        List<Long> productIds = saleDetails.stream()
                .map(sd -> sd.getProduct().getId())
                .toList();
        List<Product> products = productRepository.findAllById(productIds);
        Map<Long, Product> productMap = products.stream().collect(Collectors.toMap(Product::getId, Function.identity()));
        saleDetails.forEach(sd-> {
            Product product = productMap.get(sd.getProduct().getId());
            product.setStock(product.getStock() + sd.getUnit());
        });
        //ករណីប្រើ @Transactional – អ្នកអាចលុប saveAll() ចេញទាំងស្រុង ព្រោះ Hibernate dirty checking នឹងធ្វើបច្ចុប្បន្នភាពដោយស្វ័យប្រវត្តិ
//    productRepository.saveAll(products);
}
    @Override
    public Sale getById(Long saleId) {
        return saleRepository.findById(saleId)
                .orElseThrow(()-> new ResourceNotFoundExceptions("Sale",saleId));
    }
}

