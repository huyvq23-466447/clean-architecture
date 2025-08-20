package com.example.cleanarchitecture.domain.port.store;

import com.example.cleanarchitecture.infrastructure.entity.ContractEntity;
import java.util.Optional;

public interface ContractStore {

  Optional<ContractEntity> findById(Long id);
}
