package com.henrique.sales.ports.out;

import com.henrique.sales.application.domain.SaleDomain;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;


public interface ISaleRepository {

    SaleDomain saveProduct(SaleDomain saleDomain);
    Optional<SaleDomain> findById(Integer id);
    Page<SaleDomain> findAll(Pageable pageable);
}
