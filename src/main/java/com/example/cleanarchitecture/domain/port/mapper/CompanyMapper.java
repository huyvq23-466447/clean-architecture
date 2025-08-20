package com.example.cleanarchitecture.domain.port.mapper;

import com.example.cleanarchitecture.domain.model.Company;
import com.example.cleanarchitecture.infrastructure.entity.CompanyEntity;

public interface CompanyMapper {

  Company toDTO(CompanyEntity entity);

  CompanyEntity toEntity(Company dto);
}
