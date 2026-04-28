package com.henrique.sales.application.domain;

import java.math.BigDecimal;
import java.util.List;

public class SaleDomain {

    private Integer id;
    private List<ProductDomain> products;
    private BigDecimal totalAmount;
    private SaleStatus status;

    public SaleDomain() {
    }

    public SaleDomain(Integer id, List<ProductDomain> products, BigDecimal totalAmount, SaleStatus status) {
        this.id = id;
        this.products = products;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List<ProductDomain> getProducts() {
        return products;
    }

    public void setProducts(List<ProductDomain> products) {
        this.products = products;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount() {
        BigDecimal total = BigDecimal.ZERO;
        for (ProductDomain product : products) {
            total = total.add(product.getTotalPrice());
        }
        this.totalAmount = total;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public SaleStatus getStatus() {
        return status;
    }

    public void setStatus(SaleStatus status) {
        this.status = status;
    }
}
