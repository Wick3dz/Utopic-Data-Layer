package com.example.springsql.service;

import com.example.springsql.dto.CreateCreditApplicationRequest;
import com.example.springsql.dto.CreditApplicationResponse;

public interface CreditApplicationService {

    CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request);

    CreditApplicationResponse getCreditApplicationById(Long id);
}
