package com.example.employeemanegement.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.employeemanegement.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
     
    @Query("select a from Employee a where a.contact_no = :contactNo")
    Optional<Employee> findByContact_no(@Param("contactNo") String contactNo);

    @Query("select e.dailySalary from Employee e where e.empId = :empId")
    BigDecimal findSalaryById(@Param("empId") Integer empId);
    Optional<Employee> findByEmpIdAndAdminId(Integer empId, Integer adminId);
    List<Employee> findBynameAndAdminId(String name, Integer adminId);
    Boolean existsByEmpIdAndAdminId(Integer empId, Integer adminId);

}

