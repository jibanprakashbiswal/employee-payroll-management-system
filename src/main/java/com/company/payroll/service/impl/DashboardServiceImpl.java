package com.company.payroll.service.impl;

import com.company.payroll.dto.DashboardSummaryDto;
import com.company.payroll.entity.enums.LeaveStatus;
import com.company.payroll.repository.EmployeeRepository;
import com.company.payroll.repository.LeaveRequestRepository;
import com.company.payroll.repository.PayrollRepository;
import com.company.payroll.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.YearMonth;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final EmployeeRepository employeeRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PayrollRepository payrollRepository;

    @Override
    public DashboardSummaryDto getDashboardSummary() {
        YearMonth currentMonth = YearMonth.now();

        long totalEmployees = employeeRepository.count();
        long activeEmployees =
                employeeRepository.findByActiveTrueOrderByCreatedAtDesc().size();
        long inactiveEmployees = totalEmployees - activeEmployees;

        long pendingLeaves =
                leaveRequestRepository.findByStatus(LeaveStatus.PENDING).size();

        var payrolls = payrollRepository.findByPayMonth(currentMonth);

        BigDecimal monthlyPayroll = payrolls.stream()
                .map(payroll -> payroll.getNetSalary())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new DashboardSummaryDto(
                totalEmployees,
                activeEmployees,
                inactiveEmployees,
                pendingLeaves,
                payrolls.size(),
                monthlyPayroll,
                currentMonth.getYear(),
                currentMonth.getMonthValue()
        );
    }
}
