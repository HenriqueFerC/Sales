package com.henrique.sales.adapters.in.dto.productDto;

import com.henrique.sales.adapters.out.entity.ProductEntity;
import com.henrique.sales.application.domain.ProductDomain;

import java.math.BigDecimal;
import java.util.List;

public record DetailsProductDto(String productName, Integer quantity, BigDecimal unitaryPrice, BigDecimal totalPrice) {
        public DetailsProductDto(ProductDomain productDomain) {
                this(productDomain.getProductName(), productDomain.getQuantity(), productDomain.getUnitaryPrice(), productDomain.getTotalPrice());
        }
}
