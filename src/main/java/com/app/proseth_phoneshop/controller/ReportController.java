package com.app.proseth_phoneshop.controller;
import com.app.proseth_phoneshop.dto.BrandDTO;
import com.app.proseth_phoneshop.dto.ExpenseReportDTO;
import com.app.proseth_phoneshop.dto.ProductImportDTO;
import com.app.proseth_phoneshop.dto.ProductReportDTO;
import com.app.proseth_phoneshop.mapper.ModelMapstrucMapper;
import com.app.proseth_phoneshop.projection.ProductSold;
import com.app.proseth_phoneshop.service.BrandService;
import com.app.proseth_phoneshop.service.ModelService;
import com.app.proseth_phoneshop.service.ReportService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/reports")
public class ReportController {
  private ReportService reportService;
  @GetMapping("{startDate}/{endDate}")
  public  ResponseEntity<?> productSold(@PathVariable("startDate")LocalDate startDate,@PathVariable("endDate")LocalDate endDate){
    List<ProductSold> productSold = reportService.getProductSold(startDate, endDate);
    return ResponseEntity.ok(productSold);
  }

  @GetMapping("v2/{startDate}/{endDate}")
  public  ResponseEntity<?> productSoldV2(@PathVariable("startDate")LocalDate startDate,@PathVariable("endDate")LocalDate endDate){
    List<ProductReportDTO> productSold = reportService.getProductReport(startDate, endDate);
    return ResponseEntity.ok(productSold);
  }
  @GetMapping("expense/{startDate}/{endDate}")
  public  ResponseEntity<?> expenseReport(@PathVariable("startDate")LocalDate startDate,@PathVariable("endDate")LocalDate endDate){
    List<ExpenseReportDTO> expenseReport = reportService.getProductReportExpense(startDate, endDate);
    return ResponseEntity.ok(expenseReport);
  }


}
