package com.example.cleanarchitecture.infrastructure.adapter.store;

import com.example.cleanarchitecture.infrastructure.entity.CompanyEntity;
import com.example.cleanarchitecture.domain.port.store.CompanyStore;
import com.example.cleanarchitecture.infrastructure.adapter.store.repository.CompanyRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CompanyAdapter implements CompanyStore {

  private final CompanyRepository companyRepository;

  @Override
  public Optional<CompanyEntity> findById(Long id) {
    return companyRepository.findById(id);
  }
}
