package com.example.springsql.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springsql.service.CreditApplicationService;
import com.example.springsql.dto.*;

@RestController
@RequestMapping("/api/demo")
public class NPlusOneDemoController {
    private final CreditApplicationService creditApplicationService;

    public NPlusOneDemoController(CreditApplicationService creditApplicationService) {
        this.creditApplicationService = creditApplicationService;
    }

    @GetMapping("/n-plus-one/credit-applications")
    public List<CreditApplicationResponse> getCreditApplicationsForNPlusOneDemo(){
        return creditApplicationService.getAllCreditApplications(null);
    }

    
}
