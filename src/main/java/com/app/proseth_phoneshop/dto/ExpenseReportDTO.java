package com.app.proseth_phoneshop.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ExpenseReportDTO {
//    private Long id;
    private Long productId;
    private String productName;
    private Integer totalUnit;
    private BigDecimal totalAmount;
}

