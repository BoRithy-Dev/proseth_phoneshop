package com.app.proseth_phoneshop.spec;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ProductImportHistoryFilter {
    private LocalDate statDate;
    private LocalDate endDate;
}
