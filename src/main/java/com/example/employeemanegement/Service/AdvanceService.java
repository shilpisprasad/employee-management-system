package com.example.employeemanegement.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.example.employeemanegement.Exception.UserException;
import com.example.employeemanegement.model.Admin;
import com.example.employeemanegement.model.Advance;
import com.example.employeemanegement.repository.AdminRepository;
import com.example.employeemanegement.repository.AdvanceRepository;
import com.example.employeemanegement.repository.EmployeeRepository;

@Service
public class AdvanceService {

    AdvanceRepository advanceRepository;
    AdminRepository adminRepository;
    EmployeeRepository employeeRepository;
    public AdvanceService(AdvanceRepository advanceRepository, AdminRepository adminRepository, EmployeeRepository employeeRepository){
        this.advanceRepository = advanceRepository;
        this.adminRepository=adminRepository;
        this.employeeRepository=employeeRepository;
    }
    public Advance getAdvanceDetails(int emp_id) {

        return advanceRepository.findByEmployeeIdGropued(emp_id);
       }
    public void saveAdvance(int adminId, int id, Advance advance) {
         getActiveAdmin(adminId);
         LocalDate date= LocalDate.now();
        employeeRepository.findByEmpIdAndAdminId(id, adminId)
                        .orElseThrow(() ->new UserException("employee not found"));
        BigDecimal advanceAmount = advanceRepository.findTotalAdvanceByEmployeeIdAndDate(id,date.getMonthValue() ,date.getYear());
        BigDecimal totalAdvance = advanceAmount == null ? advance.getAmount() : advanceAmount.add(advance.getAmount());
        BigDecimal monthlySalary = employeeRepository.findSalaryById(id).multiply(BigDecimal.valueOf(30));
        if(totalAdvance.compareTo(monthlySalary) > 0) {
            throw new UserException("Advance amount exceeds salary");
        }
        advance.setEmployeeId(id);
        advanceRepository.save(advance);
    }
    private Admin getActiveAdmin(int adminId) {
        Admin admin= adminRepository.findById(adminId)
                    .orElseThrow(() -> new UserException("Admin Not Found"));
        if(!admin.isActive())
            throw new UserException("admin not found");
        return admin;
    }
    
    
}

