package com.henrique.sales.adapters.out.repository;

import com.henrique.sales.adapters.out.entity.SaleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISaleJpaRepository extends JpaRepository<SaleEntity, Integer> {
}
