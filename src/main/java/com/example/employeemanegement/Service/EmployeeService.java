package com.example.employeemanegement.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.employeemanegement.Exception.UserException;
import com.example.employeemanegement.model.Admin;
import com.example.employeemanegement.model.Employee;
import com.example.employeemanegement.model.EmployeeDetailDTO;
import com.example.employeemanegement.model.OtpRecord;
import com.example.employeemanegement.repository.AdminRepository;
import com.example.employeemanegement.repository.AdvanceRepository;
import com.example.employeemanegement.repository.AttendanceRepository;
import com.example.employeemanegement.repository.EmployeeRepository;
import com.example.employeemanegement.repository.otpRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final otpRepository otpRepository;
    private final AdminRepository adminRepository;
    private final AdvanceRepository advanceRepository;
    private final AttendanceRepository attendanceRepository;

     public EmployeeService(EmployeeRepository employeeRepository,
                            otpRepository otpRepository,
                            AdminRepository adminRepository,
                            AdvanceRepository advanceRepository,
                            AttendanceRepository attendanceRepository) {
        this.employeeRepository = employeeRepository;
        this.otpRepository = otpRepository;
        this.adminRepository = adminRepository;
        this.advanceRepository = advanceRepository;
        this.attendanceRepository = attendanceRepository;
     }
    
    public void sendOtp(String contactNo){
        if (contactNo == null || contactNo.isBlank()) {
            throw new UserException("Contact number cannot be null or empty");
        }

        Employee employee = employeeRepository.findByContact_no(contactNo)
                .orElseThrow(() -> new UserException("Phone number not registered"));

        int otp= new Random().nextInt(9000) +1000;
        OtpRecord otpRecord = otpRepository.findByPhoneNumber(contactNo)
                .orElse(new OtpRecord());
        otpRecord.setPhoneNumber(contactNo);
        otpRecord.setOtpCode(String.valueOf(otp));
        otpRecord.setExpiryTime(java.time.LocalDateTime.now().plusMinutes(2));
        otpRepository.save(otpRecord);
        System.out.println("OTP for " + contactNo + " is: " + otp);


    }

    public int verifyOtp(String contactNo, String otp) {
        OtpRecord record= otpRepository.findByPhoneNumber(contactNo)
        .orElseThrow(() -> new UserException("contect number not found!!!"));

        if (record.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new UserException("OTP expired");
        }
        if (!record.getOtpCode().equals(otp)) {
            throw new UserException("Invalid OTP");
        }

        otpRepository.delete(record);

        return employeeRepository.findByContact_no(contactNo)
                .orElseThrow(() -> new UserException("Phone number not registered"))
                .getEmpId();


    }

    public void addEmployee(Integer adminId, Employee employee) {
        getActiveAdmin(adminId);
        employee.setAdminId(adminId);

        if (!employee.isActive()) {
            employee.setActive(true);
        }

        if (employee.getJoinDate() == null) {
            employee.setJoinDate(LocalDate.now());
        }

        if (employee.getRole() == null) {
            employee.setRole("EMPLOYEE");
        }

        employeeRepository.save(employee);
    }

    public List<Employee> searchEmployees(Integer adminId, String name) {
        getActiveAdmin(adminId);
        List<Employee> employees = employeeRepository.findBynameAndAdminId(name, adminId);
        if (employees.isEmpty()) {
            throw new UserException("Employee Not Found");
        }
        return employees;
    }

    public Employee updateEmployee(Integer adminId, int id, Employee employee) {
        getActiveAdmin(adminId);
        Employee existingEmployee = employeeRepository.findByEmpIdAndAdminId(id, adminId)
                .orElseThrow(() -> new UserException("Employee Not Found"));

        employee.setEmpId(existingEmployee.getEmpId());
        employee.setAdminId(adminId);
        return employeeRepository.save(employee);
    }

    public Employee deleteEmployee(Integer adminId, int id) {
        getActiveAdmin(adminId);
        Employee employee = employeeRepository.findByEmpIdAndAdminId(id, adminId)
                .orElseThrow(() -> new UserException("Employee Not Found"));
        employeeRepository.delete(employee);
        return employee;
    }

    public EmployeeDetailDTO getEmployeeDetail(Integer adminId, int empId) {
        getActiveAdmin(adminId);
        Employee employee = employeeRepository.findByEmpIdAndAdminId(empId, adminId)
                .orElseThrow(() -> new UserException("Employee Not Found"));

        LocalDate today = LocalDate.now();
        BigDecimal advance = advanceRepository.findTotalAdvanceByEmployeeIdAndDate(
                empId,
                today.getMonthValue(),
                today.getYear());
        if (advance == null) {
            advance = BigDecimal.ZERO;
        }
        Integer presentDays = attendanceRepository.countPresentDaysCurrentMonth(empId);
        BigDecimal totalSalary = employee.getDailySalary()
                .multiply(BigDecimal.valueOf(presentDays))
                .subtract(advance);

        return new EmployeeDetailDTO(
                employee.getEmpId(),
                employee.getName(),
                employee.getAddress(),
                employee.getContact_no(),
                employee.getRole(),
                employee.getDateOfBirth(),
                employee.getDailySalary(),
                employee.getJoinDate(),
                employee.isActive(),
                advance,
                totalSalary
        );
    }
     public EmployeeDetailDTO getEmployeeDetail( int empId) {
       Employee employee= getActiveEmployee(empId);
        LocalDate today = LocalDate.now();
        BigDecimal advance = advanceRepository.findTotalAdvanceByEmployeeIdAndDate(
                empId,
                today.getMonthValue(),
                today.getYear());
        if (advance == null) {
            advance = BigDecimal.ZERO;
        }
        Integer presentDays = attendanceRepository.countPresentDaysCurrentMonth(empId);
        BigDecimal totalSalary = employee.getDailySalary()
                .multiply(BigDecimal.valueOf(presentDays))
                .subtract(advance);

        return new EmployeeDetailDTO(
                employee.getEmpId(),
                employee.getName(),
                employee.getAddress(),
                employee.getContact_no(),
                employee.getRole(),
                employee.getDateOfBirth(),
                employee.getDailySalary(),
                employee.getJoinDate(),
                employee.isActive(),
                advance,
                totalSalary
        );
    }

    private Admin getActiveAdmin(Integer adminId) {
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new UserException("Admin Not Found"));
        if (!admin.isActive()) {
            throw new UserException("Admin account is deactivated");
        }
        return admin;
    }
     private Employee getActiveEmployee(Integer Id) {
        Employee emp = employeeRepository.findById(Id)
                .orElseThrow(() -> new UserException("Employee Not Found"));
        if (!emp.isActive()) {
            throw new UserException("employee account is deactivated");
        }
        return emp;
    }

}

