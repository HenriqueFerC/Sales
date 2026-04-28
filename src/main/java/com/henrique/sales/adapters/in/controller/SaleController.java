package com.henrique.sales.adapters.in.controller;

import com.henrique.sales.adapters.in.ISaleService;
import com.henrique.sales.adapters.in.dto.saleDto.DetailsSaleDto;
import com.henrique.sales.adapters.in.dto.saleDto.RegisterSaleDto;
import com.henrique.sales.adapters.mapper.ISaleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RequiredArgsConstructor
@RestController
@RequestMapping("/sales")
public class SaleController {

    private final ISaleService saleService;
    private final ISaleMapper saleMapper;

    @PostMapping("/create")
    public ResponseEntity<DetailsSaleDto> createSale(@RequestBody RegisterSaleDto registerSaleDto, UriComponentsBuilder uriBuilder) {
        var sale = saleMapper.domainToDto(saleService.registerSale(saleMapper.dtoToDomain(registerSaleDto)));
        var uri = uriBuilder.path("/sales/{id}").buildAndExpand(sale.id()).toUri();
        return ResponseEntity.created(uri).body(sale);
    }
}
