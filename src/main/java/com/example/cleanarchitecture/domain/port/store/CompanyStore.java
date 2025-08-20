package com.example.cleanarchitecture.domain.port.store;

import com.example.cleanarchitecture.infrastructure.entity.CompanyEntity;
import java.util.Optional;

public interface CompanyStore {

  Optional<CompanyEntity> findById(Long id);
}
