package com.example.employeemanegement.Service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.example.employeemanegement.Exception.UserException;
import com.example.employeemanegement.model.Admin;
import com.example.employeemanegement.model.Employee;
import com.example.employeemanegement.model.SalaryPayment;
import com.example.employeemanegement.repository.AdminRepository;
import com.example.employeemanegement.repository.AdvanceRepository;
import com.example.employeemanegement.repository.AttendanceRepository;
import com.example.employeemanegement.repository.EmployeeRepository;
import com.example.employeemanegement.repository.SalaryPaymentRepository;

@Service
public class SalaryPaymentService {

    private final SalaryPaymentRepository salaryPaymentRepository;
    private final AdvanceRepository advanceRepository;
    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;
    private final AdminRepository adminRepository;
    public SalaryPaymentService(
            SalaryPaymentRepository salaryPaymentRepository,
            AdvanceRepository advanceRepository,
            AttendanceRepository attendanceRepository,
            EmployeeRepository employeeRepository,
            AdminRepository adminRepository) {
        this.salaryPaymentRepository = salaryPaymentRepository;
        this.advanceRepository = advanceRepository;
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
        this.adminRepository = adminRepository;
    }

    public SalaryPayment saveSalary(int adminId, int id, SalaryPayment salaryPayment) {
        getActiveAdmin(adminId);
        Employee employee = employeeRepository.findByEmpIdAndAdminId(id, adminId)
                .orElseThrow(() -> new UserException("Employee Not Found"));

        BigDecimal totalAdvance = advanceRepository.findTotalAdvanceByEmployeeIdAndDate(
                id,
                salaryPayment.getSalaryMonth(),
                salaryPayment.getSalaryYear());
        if (totalAdvance == null) {
            totalAdvance = BigDecimal.ZERO;
        }

        int presentDays = attendanceRepository.countPresentDaysGivenMonth(id, salaryPayment.getSalaryMonth(), salaryPayment.getSalaryYear() );
        BigDecimal totalSalary = employee.getDailySalary().multiply(BigDecimal.valueOf(presentDays));
        BigDecimal paidAfterDeduction = totalSalary.subtract(totalAdvance);

        salaryPayment.setAdminId(adminId);
        salaryPayment.setEmployeeId(id);
        salaryPayment.setTotalSalary(totalSalary);
        salaryPayment.setAdvanceDeducted(totalAdvance);
        salaryPayment.setPaidAfterDeduction(paidAfterDeduction);

        return salaryPaymentRepository.save(salaryPayment);
    }
    public Admin getActiveAdmin(int adminId) {
        Admin admin= adminRepository.findById(adminId)
                    .orElseThrow(() -> new UserException("Admin Not Found"));
        if(!admin.isActive())             throw new UserException("admin not found");
        return admin;
    }
    // public boolean checkSalaryPaid(int employeeId, int month, int year) {
    //     return salaryPaymentRepository.existsByEmployeeIdAndSalaryMonthAndSalaryYear(employeeId, month, year);
    // }
}

