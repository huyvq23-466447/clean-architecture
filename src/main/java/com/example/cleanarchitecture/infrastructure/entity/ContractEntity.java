package com.example.cleanarchitecture.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "contract")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ContractEntity {

  @Id
  private Long id;
}
