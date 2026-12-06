package com.app.proseth_phoneshop.spec;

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
public class SaleDetailSpec implements Specification<SaleDetail> {
    private SaleDetailFilter saleDetailFilter;
    @Override
    public @Nullable Predicate toPredicate(Root<SaleDetail> saleDetail, CriteriaQuery<?> query, CriteriaBuilder cb) {
         List<Predicate> predicates  = new ArrayList<>();
         if(Objects.nonNull(saleDetailFilter)){
             Join<SaleDetail, Sale> sale = saleDetail.join("sale");
             if(Objects.nonNull(saleDetailFilter.getStatDate())){
                predicates.add(cb.greaterThanOrEqualTo(sale.get("soleDate"),saleDetailFilter.getStatDate()));
             }
             if(Objects.nonNull(saleDetailFilter.getEndDate())){
                 predicates.add(cb.lessThanOrEqualTo(sale.get("soleDate"),saleDetailFilter.getEndDate()));
             }
         }
        return cb.and(predicates.toArray(new Predicate[0]));
    }
}
