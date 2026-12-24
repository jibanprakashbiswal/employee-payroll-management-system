package com.company.payroll.dto;

import java.math.BigDecimal;

public record DashboardSummaryDto(
        long totalEmployees,
        long activeEmployees,
        long inactiveEmployees,
        long pendingLeaves,
        long generatedPayrolls,
        BigDecimal monthlyPayroll,
        int year,
        int month
) {}
