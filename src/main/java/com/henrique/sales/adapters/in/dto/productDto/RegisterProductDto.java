package com.henrique.sales.adapters.in.dto.productDto;

import java.math.BigDecimal;
import java.util.List;

public record RegisterProductDto(
        String productName,
        Integer quantity,
        BigDecimal unitaryPrice)
{
}
