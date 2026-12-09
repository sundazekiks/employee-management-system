package com.employee_mngment.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.employee_mngment.app.model.Department;

public interface DepartmentRepository extends CrudRepository<Department, Long> {
    // Define repository methods here
    Department findByName(String name);
    
    Department findById(long id);

    @Query ("SELECT d.name AS departmentName, count(e)  AS employeeCount, sum(e.salary) AS totalSalaries FROM Department d RIGHT JOIN Employee e ON e.department.id = d.id GROUP BY d.name")
    List<DepartmentSummary>  getDepartmentSummary();


    Department findByNameIgnoreCase(String name);
}