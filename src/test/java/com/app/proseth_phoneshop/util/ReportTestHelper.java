package com.app.proseth_phoneshop.util;

import com.app.proseth_phoneshop.entity.Product;
import com.app.proseth_phoneshop.entity.ProductImportHistory;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class ReportTestHelper {
    private static Product product1 = Product.builder()
            .id(1L)
            .name("iphone 14 pro")
            .build();
    private static Product product2 = Product.builder()
            .id(2L)
            .name("iphone 13 pro")
            .build();
    private static Product product3 = Product.builder()
            .id(3L)
            .name("iphone 12 pro")
            .build();

    public static List<Product> getProducts(){
        return List.of(product1,product2);
    }
    public static List<ProductImportHistory> getProductImportHistories(){
        ProductImportHistory history1 = ProductImportHistory.builder()
                .product(product1)
                .pricePerUnit(BigDecimal.valueOf(1200))
                .importUnit(10)
                .dateImport(LocalDateTime.of(2026, 1,1,8,50))
                .build();
        ProductImportHistory history2 = ProductImportHistory.builder()
                .product(product2)
                .pricePerUnit(BigDecimal.valueOf(1000))
                .importUnit(20)
                .dateImport(LocalDateTime.of(2026, 11,4,9,50))
                .build();
        ProductImportHistory history3 = ProductImportHistory.builder()
                .product(product1)
                .pricePerUnit(BigDecimal.valueOf(1600))
                .importUnit(5)
                .dateImport(LocalDateTime.of(2026, 5,5,5,50))
                .build();

        return List.of(history1,history2,history3);
    }
}
