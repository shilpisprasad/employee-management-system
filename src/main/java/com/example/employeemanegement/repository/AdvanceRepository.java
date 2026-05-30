package com.example.employeemanegement.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.employeemanegement.model.Advance;

public interface AdvanceRepository extends JpaRepository<Advance, Integer> {

    List<Advance> findByEmployeeId(Integer emp_id);
    @Query("""
            select com.example.employeemanegement.model.Advance(a.employeeId, sum(a.amount))
            from Advance a
            where a.employeeId = :employeeId
            group by a.employeeId
            """)
    Advance findByEmployeeIdGropued(@Param("employeeId") int employeeId);

    @Query("select coalesce(sum(a.amount), 0) from Advance a where a.employeeId = :employeeId")
    BigDecimal findTotalAdvanceByEmployeeId(@Param("employeeId") int employeeId);

     
    @Query("""
            select coalesce(sum(a.amount), 0) from Advance a
            where a.employeeId = :employeeId
            and month(a.date) = :salaryMonth
            and year(a.date) = :salaryYear
            """)
    BigDecimal findTotalAdvanceByEmployeeIdAndDate(
            @Param("employeeId") int employeeId,
            @Param("salaryMonth") int salaryMonth,
            @Param("salaryYear") int salaryYear);


}

