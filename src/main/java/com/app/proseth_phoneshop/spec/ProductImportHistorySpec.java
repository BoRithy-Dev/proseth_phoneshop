package com.app.proseth_phoneshop.spec;

import com.app.proseth_phoneshop.entity.Product;
import com.app.proseth_phoneshop.entity.ProductImportHistory;
import com.app.proseth_phoneshop.entity.Sale;
import com.app.proseth_phoneshop.entity.SaleDetail;
import jakarta.persistence.criteria.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@AllArgsConstructor
public class ProductImportHistorySpec implements Specification<ProductImportHistory> {
    private ProductImportHistoryFilter importHistoryFilter;
    @Override
    public @Nullable Predicate toPredicate(Root<ProductImportHistory> importHistoryRoot, CriteriaQuery<?> query, CriteriaBuilder cb) {
         List<Predicate> predicates  = new ArrayList<>();
//        Join<ProductImportHistory, Product> sale = p.join("sale");
        if(Objects.nonNull(importHistoryFilter.getStatDate())){
            cb.greaterThanOrEqualTo(importHistoryRoot.get("dateImport"),importHistoryFilter.getStatDate());
        }
        if(Objects.nonNull(importHistoryFilter.getEndDate())){
            cb.greaterThanOrEqualTo(importHistoryRoot.get("dateImport"),importHistoryFilter.getEndDate());
        }
        Predicate predicate = cb.and(predicates.toArray(Predicate[]::new));
        return predicate;
    }
}
