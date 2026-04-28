package com.henrique.sales.adapters.out;

import com.henrique.sales.adapters.mapper.ISaleMapper;
import com.henrique.sales.adapters.out.repository.ISaleJpaRepository;
import com.henrique.sales.application.domain.SaleDomain;
import com.henrique.sales.ports.out.ISaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@RequiredArgsConstructor
@Component
public class SaleRepositoryImpl implements ISaleRepository {

    private final ISaleJpaRepository saleJpaRepository;
    private final ISaleMapper saleMapper;

    @Override
    public SaleDomain saveProduct(SaleDomain saleDomain) {
        return saleMapper.entityToDomain(
                saleJpaRepository.save(
                        saleMapper.domainToEntity(saleDomain)
                )
        );
    }

    @Override
    public Optional<SaleDomain> findById(Integer id) {
        return saleJpaRepository.findById(id)
                .map(saleMapper::entityToDomain);
    }

    @Override
    public Page<SaleDomain> findAll(Pageable pageable) {
        return saleJpaRepository.findAll(pageable)
                .map(saleMapper::entityToDomain);
    }
}
