package com.example.cleanarchitecture.infrastructure.adapter.mapper;

import com.example.cleanarchitecture.domain.model.Company;
import com.example.cleanarchitecture.domain.port.mapper.CompanyMapper;
import com.example.cleanarchitecture.infrastructure.adapter.mapper.mapstruct.CompanyMapstruct;
import com.example.cleanarchitecture.infrastructure.entity.CompanyEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CompanyMapperImpl implements CompanyMapper {

  private final CompanyMapstruct companyMapstruct;

  @Override
  public Company toDTO(CompanyEntity entity) {
    return companyMapstruct.toDTO(entity);
  }

  @Override
  public CompanyEntity toEntity(Company dto) {
    return companyMapstruct.toEntity(dto);
  }
}
