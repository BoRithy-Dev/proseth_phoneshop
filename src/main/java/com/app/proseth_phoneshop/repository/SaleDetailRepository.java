package com.app.proseth_phoneshop.repository;

import com.app.proseth_phoneshop.entity.Sale;
import com.app.proseth_phoneshop.entity.SaleDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SaleDetailRepository extends JpaRepository<SaleDetail, Long>, JpaSpecificationExecutor<SaleDetail> {
//    List<Brand> findByName(String name);
   List<SaleDetail> findBySaleId(Long saleId);
}
