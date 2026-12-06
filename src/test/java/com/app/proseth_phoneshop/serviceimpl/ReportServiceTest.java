package com.app.proseth_phoneshop.serviceimpl;

import com.app.proseth_phoneshop.dto.ExpenseReportDTO;
import com.app.proseth_phoneshop.entity.Product;
import com.app.proseth_phoneshop.entity.ProductImportHistory;
import com.app.proseth_phoneshop.repository.ProductImportHistoryRepository;
import com.app.proseth_phoneshop.repository.ProductRepository;
import com.app.proseth_phoneshop.repository.SaleDetailRepository;
import com.app.proseth_phoneshop.repository.SaleRepository;
import com.app.proseth_phoneshop.service.ReportService;
import com.app.proseth_phoneshop.spec.ProductImportHistorySpec;
import com.app.proseth_phoneshop.util.ReportTestHelper;
import org.h2.command.dml.MergeUsing;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ReportServiceTest {
    @Mock
    private SaleRepository saleRepository;
    @Mock
    private SaleDetailRepository saleDetailRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private  ProductImportHistoryRepository productImportHistoryRepository;
    private ReportService reportService;
    @BeforeEach
    public void setup(){
        reportService = new ReportServiceImpl(saleRepository,saleDetailRepository,productRepository,productImportHistoryRepository);
    }
    @Test
    public void testGetExpenseReport(){
         //before
        List<ProductImportHistory> importHistories = ReportTestHelper.getProductImportHistories();
        List<Product> products = ReportTestHelper.getProducts();
        //when
        when(productImportHistoryRepository.findAll(any(ProductImportHistorySpec.class)))
                .thenReturn(importHistories);
        when(productRepository.findAllById(anySet())).thenReturn(products);
        List<ExpenseReportDTO> reportExpense = reportService.getProductReportExpense(LocalDate.now().minusMonths(1), LocalDate.now());
        //than
        assertEquals(2, reportExpense.size());
    }

}
