package com.example.cleanarchitecture.infrastructure.adapter.store;

import com.example.cleanarchitecture.domain.port.store.ContractStore;
import com.example.cleanarchitecture.infrastructure.entity.ContractEntity;
import com.example.cleanarchitecture.infrastructure.adapter.store.repository.ContractRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ContractAdapter implements ContractStore {

  private final ContractRepository contractRepository;

  public Optional<ContractEntity> findById(Long id) {
    return contractRepository.findById(id);
  }
}
