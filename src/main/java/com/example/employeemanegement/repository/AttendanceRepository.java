package com.example.employeemanegement.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.employeemanegement.model.Attendance;
import com.example.employeemanegement.model.AttendanceDTO;
import com.example.employeemanegement.model.EmployeDTO;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer>{

@Query("""
        select new com.example.employeemanegement.model.EmployeDTO(e.empId, e.name, a.attendanceDate, a.status)
        from Employee e
        left join Attendance a on e.empId = a.empId and a.attendanceDate= :date
        where e.adminId= :adminId
        and e.isActive= true
        """)
        List<EmployeDTO> findEmployeeStatusByAdminId(@Param("adminId") Integer adminId, 
                                                     @Param("date") LocalDate date);
@Query("""
        select new com.example.employeemanegement.model.EmployeDTO(e.empId, e.name, a.attendanceDate, a.status)
        from Employee e inner join Attendance a on e.empId = a.empId 
        where e.adminId= :adminId
        and e.isActive= true
        and month(a.attendanceDate)= :month
        and year(a.attendanceDate)= :year
        """)
        List<EmployeDTO> getEmployeMonthlyReport(@Param("adminId") Integer adminid,
                                                @Param("month") Integer month,
                                                @Param("year") Integer year );


@Query("""
        select count(a)
        from Attendance a
        where a.empId = :empId
        and a.status = 'P'
        and month(a.attendanceDate) = month(current_date)
        and year(a.attendanceDate) = year(current_date)
        """)
Integer countPresentDaysCurrentMonth(@Param("empId") Integer empId);

@Query("""
SELECT new com.example.employeemanegement.model.AttendanceDTO(
    a.attendanceDate,
    a.status,
    a.mtime
)
FROM Attendance a
WHERE a.empId = :empId
AND a.attendanceDate >= :joinDate
""")
List<AttendanceDTO> getAttendanceData(
        @Param("empId") int empId,
        @Param("joinDate") LocalDate joinDate
);

@Query("""
        select count(a)
        from Attendance a
        where a.empId = :empId
        and a.status = 'P'
        and month(a.attendanceDate) = :month
        and year(a.attendanceDate) = :year
        """)
Integer countPresentDaysGivenMonth(@Param("empId") Integer empId, @Param("month") Integer month, @Param("year") Integer year);
Attendance findByEmpIdAndAttendanceDate(int empId, LocalDate attendanceDate);
}
