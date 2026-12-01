package com.app.proseth_phoneshop.spec;

import lombok.Data;

import java.time.LocalDate;
@Data
public class SaleDetailFilter {
    private LocalDate statDate;
    private LocalDate endDate;
}
