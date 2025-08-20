package com.example.cleanarchitecture.domain.port.mapper;

import com.example.cleanarchitecture.domain.model.CompanyDTO;
import com.example.cleanarchitecture.infrastructure.entity.CompanyEntity;

public interface CompanyMapper {

  CompanyDTO toDTO(CompanyEntity entity);

  CompanyEntity toEntity(CompanyDTO dto);
}
