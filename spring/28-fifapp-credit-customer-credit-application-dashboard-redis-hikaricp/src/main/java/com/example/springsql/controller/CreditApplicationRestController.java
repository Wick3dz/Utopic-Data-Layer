package com.example.springsql.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.springsql.service.*;
import com.example.springsql.common.*;
import com.example.springsql.dto.*;
import com.example.springsql.dao.*;
import com.example.springsql.entity.*;

@RestController
@RequestMapping("/api")
public class CreditApplicationRestController {

    private final CreditApplicationService creditApplicationService;

    public CreditApplicationRestController(CreditApplicationService creditApplicationService) {
        this.creditApplicationService = creditApplicationService;
    }

    @GetMapping("/credit-applications/{creditApplicationId}")
    public CreditApplicationResponse getCreditApplication(@PathVariable Long creditApplicationId) {
        CreditApplicationResponse creditApplication = creditApplicationService.getCreditApplicationById(
                creditApplicationId);

        if (creditApplication == null) {
            throw new CreditApplicationNotFoundException(creditApplicationId);
        }

        return creditApplication;
    }

    @PostMapping("/credit-applications")
    @ResponseStatus(HttpStatus.CREATED)
    public CreditApplicationResponse addCreditApplication(@RequestBody CreateCreditApplicationRequest request) {
        return creditApplicationService.createCreditApplication(request);
    }

    @GetMapping("/credit-applications")
    public List<CreditApplicationResponse> getAll(
            @RequestParam(required = false) String status) {
        return creditApplicationService.getAllCreditApplications(status);
    }

    @GetMapping("/credit-applications/{creditApplicationId}/summary")
    public CreditApplicationSummaryResponse getCreditApplicationSummary(@PathVariable Long creditApplicationId) {
        CreditApplicationSummaryResponse summary = creditApplicationService.getCreditApplicationSummary(creditApplicationId);

        if (summary == null) {
            throw new CreditApplicationNotFoundException(creditApplicationId);
        }

        return summary;
    
    }

    @GetMapping("/credit-applications/dashboard")
    public CreditApplicationDashboardResponse getDashboard (@RequestParam Long branchId) {
        return creditApplicationService.getDashboard(branchId);
    }
}
