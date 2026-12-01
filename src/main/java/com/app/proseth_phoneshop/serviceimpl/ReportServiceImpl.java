package com.app.proseth_phoneshop.serviceimpl;

import com.app.proseth_phoneshop.dto.ExpenseReportDTO;
import com.app.proseth_phoneshop.dto.ProductReportDTO;
import com.app.proseth_phoneshop.dto.ProductSoldDTO;
import com.app.proseth_phoneshop.entity.Product;

import com.app.proseth_phoneshop.entity.ProductImportHistory;
import com.app.proseth_phoneshop.entity.SaleDetail;
import com.app.proseth_phoneshop.projection.ProductSold;
import com.app.proseth_phoneshop.repository.ProductImportHistoryRepository;
import com.app.proseth_phoneshop.repository.ProductRepository;
import com.app.proseth_phoneshop.repository.SaleDetailRepository;
import com.app.proseth_phoneshop.repository.SaleRepository;
import com.app.proseth_phoneshop.service.ReportService;
import com.app.proseth_phoneshop.spec.ProductImportHistoryFilter;
import com.app.proseth_phoneshop.spec.ProductImportHistorySpec;
import com.app.proseth_phoneshop.spec.SaleDetailFilter;
import com.app.proseth_phoneshop.spec.SaleDetailSpec;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class ReportServiceImpl implements ReportService {
    private final SaleRepository saleRepository;
    private final SaleDetailRepository saleDetailRepository;
    private final ProductRepository productRepository;
    private final ProductImportHistoryRepository productImportHistoryRepository;

    @Override
    public List<ProductSold> getProductSold(LocalDate startDate, LocalDate endDate) {
        return saleRepository.findProductSold(startDate, endDate);
    }

    @Override
    public List<ProductReportDTO> getProductReport(LocalDate startDate, LocalDate endDate) {
        List<ProductReportDTO> list = new ArrayList<>();
        SaleDetailFilter saleDetailFilter = new SaleDetailFilter();
        saleDetailFilter.setStatDate(startDate);
        saleDetailFilter.setEndDate(endDate);
        Specification<SaleDetail> spec = new SaleDetailSpec(saleDetailFilter);
        List<SaleDetail> saleDetailList = saleDetailRepository.findAll(spec);
        List<Long> productIds = saleDetailList.stream()
                .map(sd -> sd.getProduct().getId())
                .toList();
        Map<Long, Product> productMap = productRepository.findAllById(productIds).stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));

        Map<Product, List<SaleDetail>> saleDetailListMap = saleDetailList.stream().collect(Collectors.groupingBy(SaleDetail::getProduct));
        for (var entry:saleDetailListMap.entrySet()){
            Product product = productMap.get(entry.getKey().getId());
            List<SaleDetail> sdList = entry.getValue();

            Integer unit = sdList.stream().map(SaleDetail::getUnit)
                    .reduce(0, (a, b) -> a + b);
 // version1
//            Double doubleStream = sdList.stream().map(sd -> sd.getUnit() * sd.getAmount().doubleValue())
//                    .reduce(0d,(a,b)->a+b);

            double totalAmount = sdList.stream()
                    .mapToDouble(sd -> sd.getUnit() * sd.getAmount().doubleValue())
                    .sum();
            
            ProductReportDTO reportDTO = new ProductReportDTO();
            reportDTO.setProductId(product.getId());
            reportDTO.setProductName(product.getName());
            reportDTO.setUnit(unit);
            reportDTO.setTotalAmount(BigDecimal.valueOf(totalAmount));
            list.add(reportDTO);
        }
        return list;
    }

    @Override
    public List<ExpenseReportDTO> getProductReportExpense(LocalDate startDate, LocalDate endDate) {
        ProductImportHistoryFilter importHistoryFilter = new ProductImportHistoryFilter();
        importHistoryFilter.setStatDate(startDate);
        importHistoryFilter.setEndDate(endDate);

        ProductImportHistorySpec importHistorySpec = new ProductImportHistorySpec(importHistoryFilter);
        List<ProductImportHistory> importHistoryList = productImportHistoryRepository.findAll(importHistorySpec);
//        importHistoryList.stream().collect(Collectors.groupingBy(pi->pi.getProduct())); old version
        Set<Long> productIds = importHistoryList.stream()
                .map(his -> his.getProduct().getId()).collect(Collectors.toSet());

        List<Product> products = productRepository.findAllById(productIds);
//        products.stream().collect(Collectors.toMap(p->p.getId(),p->p));
        Map<Long, Product> productMap = products.stream().collect(Collectors.toMap(Product::getId, p -> p));


        Map<Product, List<ProductImportHistory>> importListMap = importHistoryList
                .stream()
                .collect(Collectors.groupingBy(ProductImportHistory::getProduct));

        List<ExpenseReportDTO>  expenseReportDTOs = new ArrayList<>();
        for(var entry :importListMap.entrySet()){
            Product product = productMap.get(entry.getKey().getId());
            List<ProductImportHistory> pihList = entry.getValue();
            Integer unit = pihList.stream().map(ProductImportHistory::getImportUnit)
                    .reduce(0, (a, b) -> a + b);

            double totalAmount = pihList.stream()
                    .mapToDouble(pih -> pih.getImportUnit() * pih.getTotalCost().doubleValue())
                    .sum();
            var expenseReportDTO = new ExpenseReportDTO();
            expenseReportDTO.setProductId(product.getId());
            expenseReportDTO.setProductName(product.getName());
            expenseReportDTO.setTotalUnit(unit);
            expenseReportDTO.setTotalAmount(BigDecimal.valueOf(totalAmount));
            expenseReportDTOs.add(expenseReportDTO);

        }
        return expenseReportDTOs;
    }

}
