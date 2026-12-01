package com.app.proseth_phoneshop.service;

import com.app.proseth_phoneshop.dto.ExpenseReportDTO;
import com.app.proseth_phoneshop.dto.ProductImportDTO;
import com.app.proseth_phoneshop.dto.ProductReportDTO;
import com.app.proseth_phoneshop.dto.ProductSoldDTO;
import com.app.proseth_phoneshop.projection.ProductSold;

import java.time.LocalDate;
import java.util.List;

public interface ReportService {
    List<ProductSold> getProductSold(LocalDate startDate, LocalDate endDate);
    List<ProductReportDTO> getProductReport(LocalDate startDate, LocalDate endDate);
    List<ExpenseReportDTO> getProductReportExpense(LocalDate startDate, LocalDate endDate);
}

