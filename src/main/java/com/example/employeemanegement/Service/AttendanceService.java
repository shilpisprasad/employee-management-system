package com.example.employeemanegement.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employeemanegement.Exception.UserException;
import com.example.employeemanegement.model.Admin;
import com.example.employeemanegement.model.Attendance;
import com.example.employeemanegement.model.AttendanceDTO;
import com.example.employeemanegement.model.EmployeDTO;
import com.example.employeemanegement.model.Employee;
import com.example.employeemanegement.model.attendenceDto;
import com.example.employeemanegement.repository.AdminRepository;
import com.example.employeemanegement.repository.AttendanceRepository;
import com.example.employeemanegement.repository.EmployeeRepository;
@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;
    private final AdminRepository adminRepository;

    public AttendanceService(AttendanceRepository attendanceRepository,
                             EmployeeRepository employeeRepository,
                             AdminRepository adminRepository){
        this.attendanceRepository= attendanceRepository;
        this.employeeRepository = employeeRepository;
        this.adminRepository = adminRepository;
    }

    public List<EmployeDTO> getEmployeeStatus(Integer adminId, String date) {
        getActiveAdmin(adminId);
        LocalDate attendanceDate = date == null || date.isEmpty() ? LocalDate.now() : LocalDate.parse(date);
        return attendanceRepository.findEmployeeStatusByAdminId(adminId, attendanceDate);
    }

    public void saveStatus(Integer adminId, AttendanceDTO attendence) {
        getActiveAdmin(adminId);
        LocalDate attendanceDate = attendence.getAttendance_date();
        int empId = attendence.getEmp_id();
        String status = attendence.getStatus().toUpperCase();

        if (!status.equals("P") && !status.equals("A") && !status.equals("H")) {
            throw new UserException("Status must be P, A, or H");
        }

        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new UserException("Employee Not Found"));

        if (!employee.getAdminId().equals(adminId)) {
            throw new UserException("You cannot mark attendance for this employee");
        }
        Attendance attendance = attendanceRepository.findByEmpIdAndAttendanceDate(empId, attendanceDate);

        if(attendance != null){
            attendance.setStatus(status);
        } else {
            
            attendance = new Attendance();
            attendance.setEmpId(empId);
            attendance.setAttendanceDate(attendanceDate);
            attendance.setStatus(status);
        }
        attendanceRepository.save(attendance);
    }
    public void saveEmployeeStatus(Integer adminId, Attendance attendence){
         getActiveAdmin(adminId);

         int empId= attendence.getEmpId();
         String status= attendence.getStatus().toUpperCase();
    
        if (!status.equals("P") && !status.equals("A") && !status.equals("H")) {
            throw new UserException("Status must be P, A, or H");
        }
         Employee employee = employeeRepository.findById(empId)
                    .orElseThrow(() -> new UserException("Employee Not Found"));
        if (!employee.getAdminId().equals(adminId)) {
                throw new UserException("You cannot mark attendance for this employee");
            }
        
        attendanceRepository.save(attendence);
    }
    
    
    public List<EmployeDTO> getMonthlyReport(Integer adminId, int month, int year) { 
        getActiveAdmin(adminId);
        LocalDate current = LocalDate.now();
        if (year > current.getYear() ||
            (year == current.getYear() && month > current.getMonthValue())) {
            throw new UserException("Future month is invalid");
        }
        return attendanceRepository.getEmployeMonthlyReport(adminId, month, year);
        
    }

    public List<AttendanceDTO> getEmployeeAllattendence(Integer id, String role, int emp_id) {
    Employee employee = employeeRepository.findById(emp_id).orElseThrow(() -> new UserException("Employee Not Found"));
    if(role.equals("ADMIN")){
        getActiveAdmin(id);
        if (!employee.getAdminId().equals(id)) {
                throw new UserException(" employee attendence cant access");
            }
    }
    List<AttendanceDTO> attendanceDTO= attendanceRepository.getAttendanceData(emp_id, employee.getJoinDate());
    return attendanceDTO;
    }

    private Admin getActiveAdmin(Integer adminId) {
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new UserException("Admin Not Found"));
        if (!admin.isActive()) {
            throw new UserException("Admin account is deactivated");
        }
        return admin;
    }
    
}


    // public void saveStatus(Integer adminId, attendenceDto attendence) {
    //     getActiveAdmin(adminId);
    //     LocalDate attendanceDate = attendence.getAttendance_date();

    //     for (Attendance empAttendance : attendence.getAttendence()) {
    //         int empId = empAttendance.getEmp_id();
    //         String status = empAttendance.getStatus().toUpperCase();

    //         if (!status.equals("P") && !status.equals("A") && !status.equals("H")) {
    //             throw new UserException("Status must be P, A, or H");
    //         }

    //         Employee employee = employeeRepository.findById(empId)
    //                 .orElseThrow(() -> new UserException("Employee Not Found"));

    //         if (!employee.getAdminId().equals(adminId)) {
    //             throw new UserException("You cannot mark attendance for this employee");
    //         }

    //         empAttendance.setStatus(status);
    //         empAttendance.setAttendance_date(attendanceDate);
    //         attendanceRepository.save(empAttendance);
    //     }
    // }
