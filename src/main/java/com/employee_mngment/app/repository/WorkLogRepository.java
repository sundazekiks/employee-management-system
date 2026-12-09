package com.employee_mngment.app.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.employee_mngment.app.model.WorkLogs;

public interface WorkLogRepository extends CrudRepository<WorkLogs, Long>{
    @Query ("SELECT e.firstName AS firstName, e.lastName AS lastName, wl.workDate AS workDate, wl.hoursWorked AS hoursWorked FROM WorkLogs wl LEFT JOIN Employee e ON wl.employee.id = e.id WHERE wl.workDate <= :date")
    Iterable<WorkLogSummary> getCurrentLogs(LocalDate date);

    @Query ("SELECT e.firstName AS firstName, e.lastName AS lastName, wl.workDate AS workDate, wl.hoursWorked AS hoursWorked FROM WorkLogs wl LEFT JOIN Employee e ON wl.employee.id = e.id WHERE wl.workDate <= :date AND e.department.id = :departmentId")
    Iterable<WorkLogSummary> getCurrentLogsByDepartment(@Param("date")LocalDate date, @Param("departmentId") Long departmentId);
}
