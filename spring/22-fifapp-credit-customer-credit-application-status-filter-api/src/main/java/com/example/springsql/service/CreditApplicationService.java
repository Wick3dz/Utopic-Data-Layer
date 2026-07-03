package com.example.springsql.service;

import java.util.List;

import com.example.springsql.dto.CreateCreditApplicationRequest;
import com.example.springsql.dto.CreditApplicationResponse;

public interface CreditApplicationService {
    List<CreditApplicationResponse> getAllCreditApplications(String Status);

    CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request);

    CreditApplicationResponse getCreditApplicationById(Long id);
}
