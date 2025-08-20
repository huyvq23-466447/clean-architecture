package com.example.cleanarchitecture.presentation.restful;

import com.example.cleanarchitecture.application.service.contract.ContractService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class ContractController {

  private final ContractService contractService;
}
