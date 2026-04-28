package com.henrique.sales.application.service;

import com.henrique.sales.adapters.in.ISaleService;
import com.henrique.sales.application.domain.ProductDomain;
import com.henrique.sales.application.domain.SaleDomain;
import com.henrique.sales.application.domain.SaleStatus;
import com.henrique.sales.exceptions.ResourceNotFoundException;
import com.henrique.sales.ports.out.ISaleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SaleServiceImpl implements ISaleService {

    public final ISaleRepository saleRepository;

    public SaleServiceImpl(ISaleRepository saleRepository) {
        this.saleRepository = saleRepository;
    }

    @Override
    public SaleDomain registerSale(SaleDomain saleDomain) {
        saleDomain.getProducts().forEach(ProductDomain::setTotalPrice);
        saleDomain.setTotalAmount();
        saleDomain.setStatus(SaleStatus.PENDING);
        return saleRepository.saveProduct(saleDomain);
    }

    @Override
    public SaleDomain findSaleById(Integer id) {
        return saleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sale not found!"));
    }

    @Override
    public Page<SaleDomain> findAllSales(Pageable pageable) {
        return saleRepository.findAll(pageable);
    }

    @Override
    public SaleDomain cancelSale(Integer id) {
        SaleDomain existingSale = findSaleById(id);
        existingSale.setStatus(SaleStatus.CANCELLED);
        return saleRepository.saveProduct(existingSale);
    }
}
