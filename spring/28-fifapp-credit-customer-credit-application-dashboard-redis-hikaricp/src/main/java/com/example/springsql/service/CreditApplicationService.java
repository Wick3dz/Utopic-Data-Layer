package com.example.springsql.service;

import java.util.List;

import com.example.springsql.dto.*;

public interface CreditApplicationService {
    List<CreditApplicationResponse> getAllCreditApplications(String Status);

    CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request);

    CreditApplicationResponse getCreditApplicationById(Long id);

    CreditApplicationSummaryResponse getCreditApplicationSummary(Long id);

    CreditApplicationDashboardResponse getDashboard(Long branchId);
}
