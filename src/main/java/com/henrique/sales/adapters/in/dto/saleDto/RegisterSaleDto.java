package com.henrique.sales.adapters.in.dto.saleDto;

import com.henrique.sales.adapters.in.dto.productDto.RegisterProductDto;

import java.util.List;

public record RegisterSaleDto(
        List<RegisterProductDto> products) {
}
