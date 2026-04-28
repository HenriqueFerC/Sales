package com.henrique.sales.adapters.mapper;

import com.henrique.sales.adapters.in.dto.saleDto.DetailsSaleDto;
import com.henrique.sales.adapters.in.dto.saleDto.RegisterSaleDto;
import com.henrique.sales.adapters.out.entity.SaleEntity;
import com.henrique.sales.application.domain.SaleDomain;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ISaleMapper {

    SaleDomain entityToDomain(SaleEntity saleEntity);

    SaleEntity domainToEntity(SaleDomain saleDomain);

    SaleDomain dtoToDomain(RegisterSaleDto saleDto);

    DetailsSaleDto domainToDto(SaleDomain saleDomain);
}
