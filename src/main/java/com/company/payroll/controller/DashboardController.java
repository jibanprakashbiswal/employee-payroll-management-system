package com.company.payroll.controller;

import com.company.payroll.dto.DashboardSummaryDto;
import com.company.payroll.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary")
    public DashboardSummaryDto getDashboardSummary() {
        return dashboardService.getDashboardSummary();
    }
}
