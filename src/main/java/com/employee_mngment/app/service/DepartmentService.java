package com.employee_mngment.app.service;

import java.util.List;
import java.util.Scanner;

import org.springframework.stereotype.Service;

import com.employee_mngment.app.model.Department;
import com.employee_mngment.app.repository.DepartmentRepository;
import com.employee_mngment.app.repository.DepartmentSummary;

@Service 
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final Scanner scanner;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
        this.scanner = new Scanner(System.in);
    }

    public Iterable<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(long id) {
        return departmentRepository.findById(id);
    }

    public Department getDepartmentByName(String name) {
        return departmentRepository.findByNameIgnoreCase(name);
    }

    public Department AddDepartment() {
        Department department = new Department();

        System.out.print("Enter department name: ");
        String name = scanner.nextLine();

        department.setName(name);
        
        // Set department properties here (e.g., name, description)
        departmentRepository.save(department);

        return department;
    }

    public void editDepartment(Department department) {
        System.out.print("Enter new department name (leave blank to keep current): ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) {
            department.setName(name);
        }

        // Update other department properties here if needed

        departmentRepository.save(department);
    }


    public void getAllDepartmentTotalSalaries() {
        List<DepartmentSummary> summary = departmentRepository.getDepartmentSummary();
            if (summary.isEmpty()) {
                System.out.println("No department data found.");
                return;
            }

            System.out.println("============================================================");
            System.out.printf("%-25s | %-10s | %-18s%n", "DEPARTMENT", "EMPLOYEES", "TOTAL SALARIES");
            System.out.println("------------------------------------------------------------");

            for (DepartmentSummary ds : summary) {
                String deptName = (ds.getDepartmentName() != null) ? ds.getDepartmentName() : "Unassigned";
                long count = (ds.getEmployeeCount() != null) ? ds.getEmployeeCount() : 0L;
                double totalSalary = (ds.getTotalSalaries() != null) ? ds.getTotalSalaries() : 0.0;

                System.out.printf("%-25s | %-10d | PHP %,14.2f%n", deptName, count, totalSalary);
            }

            System.out.println("============================================================");
    }

}
