package com.example.cleanarchitecture.infrastructure.adapter.store.repository;

import com.example.cleanarchitecture.infrastructure.entity.ContractEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractRepository extends JpaRepository<ContractEntity, Long> {

}
