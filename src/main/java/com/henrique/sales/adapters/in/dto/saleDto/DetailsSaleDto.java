package com.henrique.sales.adapters.in.dto.saleDto;

import com.henrique.sales.adapters.in.dto.productDto.DetailsProductDto;
import com.henrique.sales.application.domain.SaleDomain;
import com.henrique.sales.application.domain.SaleStatus;

import java.math.BigDecimal;
import java.util.List;

public record DetailsSaleDto(Integer id, BigDecimal totalAmount, SaleStatus status, List<DetailsProductDto> products) {
        public DetailsSaleDto(SaleDomain saleDomain) {
            this(saleDomain.getId(), saleDomain.getTotalAmount(), saleDomain.getStatus(), saleDomain.getProducts().stream().map(DetailsProductDto::new).toList());
        }
}
