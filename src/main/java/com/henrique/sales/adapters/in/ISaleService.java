package com.henrique.sales.adapters.in;

import com.henrique.sales.application.domain.SaleDomain;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ISaleService {
    SaleDomain registerSale(SaleDomain saleDomain);
    SaleDomain findSaleById(Integer id);
    Page<SaleDomain> findAllSales(Pageable pageable);
    SaleDomain cancelSale(Integer id);
}
