package com.app.proseth_phoneshop.repository;

import com.app.proseth_phoneshop.dto.ExpenseReportDTO;
import com.app.proseth_phoneshop.entity.ProductImportHistory;
import com.app.proseth_phoneshop.spec.ProductImportHistorySpec;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductImportHistoryRepository extends JpaRepository<ProductImportHistory,Long>, JpaSpecificationExecutor<ProductImportHistory> {

}
