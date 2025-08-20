package com.example.cleanarchitecture.infrastructure.adapter.mapper.mapstruct;

import com.example.cleanarchitecture.domain.model.CompanyDTO;
import com.example.cleanarchitecture.infrastructure.entity.CompanyEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompanyMapstruct {
  CompanyEntity toEntity(CompanyDTO dto);

  CompanyDTO toDTO(CompanyEntity entity);
}
