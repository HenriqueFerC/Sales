package com.henrique.sales.application.domain;

import java.math.BigDecimal;
import java.math.MathContext;

public class ProductDomain {

    private Integer id;
    private String productName;
    private Integer quantity;
    private BigDecimal unitaryPrice;
    private BigDecimal totalPrice;
    private Integer saleId;


    public ProductDomain() {
    }

    public ProductDomain(Integer id, String productName, Integer quantity, BigDecimal unitaryPrice, BigDecimal totalPrice, Integer saleId) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.unitaryPrice = unitaryPrice;
        this.totalPrice = totalPrice;
        this.saleId = saleId;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Integer getSaleId() {
        return saleId;
    }

    public void setSaleId(Integer saleId) {
        this.saleId = saleId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitaryPrice() {
        return unitaryPrice;
    }

    public void setUnitaryPrice(BigDecimal unitaryPrice) {
        this.unitaryPrice = unitaryPrice;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice() {
        this.totalPrice = this.unitaryPrice.multiply(new BigDecimal(quantity));
    }
}
