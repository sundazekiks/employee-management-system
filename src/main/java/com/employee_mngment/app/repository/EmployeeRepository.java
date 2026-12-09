package com.employee_mngment.app.repository;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.employee_mngment.app.model.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Long> {
    // Define repository methods here

    Iterable<Employee> findByDepartmentId(Long departmentId);

    @Query("SELECT e FROM Employee e  LEFT JOIN FETCH e.department")
    List<Employee> findAllWithDepartment();
    @Query ("SELECT e FROM Employee e LEFT JOIN FETCH e.department WHERE e.department.id = :departmentId")
    Iterable<Employee> findEmployeesByDepartmentId(Long departmentId);

    Employee findById(long id);


}
