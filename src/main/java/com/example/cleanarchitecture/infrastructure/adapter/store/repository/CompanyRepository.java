package com.example.cleanarchitecture.infrastructure.adapter.store.repository;

import com.example.cleanarchitecture.infrastructure.entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<CompanyEntity,Long> {

}
