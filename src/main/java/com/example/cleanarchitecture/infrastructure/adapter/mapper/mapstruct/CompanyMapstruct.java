package com.example.cleanarchitecture.infrastructure.adapter.mapper.mapstruct;

import com.example.cleanarchitecture.domain.model.Company;
import com.example.cleanarchitecture.infrastructure.entity.CompanyEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompanyMapstruct {
  CompanyEntity toEntity(Company dto);

  Company toDTO(CompanyEntity entity);
}
