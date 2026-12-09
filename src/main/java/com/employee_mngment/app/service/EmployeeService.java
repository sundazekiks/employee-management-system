package com.employee_mngment.app.service;

import java.util.Scanner;

import org.springframework.stereotype.Service;

import com.employee_mngment.app.model.Department;
import com.employee_mngment.app.model.Employee;
import com.employee_mngment.app.repository.DepartmentRepository;
import com.employee_mngment.app.repository.EmployeeRepository;

@Service  
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final Scanner scanner;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.scanner = new Scanner(System.in);
        this.departmentRepository = departmentRepository;
    }

    public Iterable<Employee> getAllEmployees() {
        return employeeRepository.findAllWithDepartment();
    }

    public Employee getEmployeeById(long id) {
        return employeeRepository.findById(id);
    }

    public void editEmployee(Employee employee) {
        System.out.print("Enter new first name (leave blank to keep current): ");
        String firstName = scanner.nextLine().trim();
        if (!firstName.isEmpty()) {
            employee.setFirstName(firstName);
        }

        System.out.print("Enter new last name (leave blank to keep current): ");
        String lastName = scanner.nextLine().trim();
        if (!lastName.isEmpty()) {
            employee.setLastName(lastName);
        }

        System.out.print("Enter new address (leave blank to keep current): ");
        String address = scanner.nextLine().trim();
        if (!address.isEmpty()) {
            employee.setAddress(address);
        }

        System.out.print("Enter new department (leave blank to keep current): ");
        String department = scanner.nextLine().trim();
        if (!department.isEmpty()) {
            Department departmentObj = departmentRepository.findByNameIgnoreCase(department);
            if (departmentObj == null) {
                System.out.println("Department not found. Please add the department first.");
                return;
            }
            employee.setDepartment(departmentObj);
        }

        System.out.print("Enter new salary (leave blank to keep current): ");
        String salaryInput = scanner.nextLine().trim();
        if (!salaryInput.isEmpty()) {
            Double salary = Double.valueOf(salaryInput);
            employee.setSalary(salary);
        }

        employeeRepository.save(employee);
        System.out.println("Employee updated successfully.");
    }

    public void getEmployeesByDepartmentId(Long departmentId) {
        Iterable<Employee> employees = employeeRepository.findEmployeesByDepartmentId(departmentId);
        if (!employees.iterator().hasNext()) {
            System.out.println("No employees found for the specified department.");
            return;
        }

        String format = "%-18s | %-18s | %-10s | %-22s%n";
        System.out.printf(format, "First Name", "Last Name", "ID", "Department");
        System.out.println("-".repeat(77));

        for (Employee employee : employees) {
            String departmentName = employee.getDepartment() != null
                    ? employee.getDepartment().getName()
                    : "Unassigned";

            System.out.printf(format,
                    employee.getFirstName(),
                    employee.getLastName(),
                    employee.getId(),
                    departmentName);
        }
    }


    public void saveEmployee() {
        Employee employee = new Employee();
        
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine().trim();
        System.out.print("Address: ");
        String address = scanner.nextLine().trim();
        System.out.print("Department: // leave blank for unassigned: ");
        String department = scanner.nextLine().trim();
        System.out.print("Salary: // leave blank for unassigned:");
        String salaryInput = scanner.nextLine().trim();
        Double salary = salaryInput.isEmpty() ? 0 : Double.valueOf(salaryInput);
        employee.setSalary(salary);
        

        if (department.isEmpty()) {
            employee.setDepartment(null);
        } else {
            Department departmentObj = departmentRepository.findByNameIgnoreCase(department);
            if (departmentObj == null) {
                System.out.println("Department not found. Please add the department first.");
                return;
            }
            employee.setDepartment(departmentObj);
        }

        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setAddress(address);
        
        employeeRepository.save(employee);
        System.out.println("Employee saved successfully.");
    }

    public void printEmployeesIncludingTheirSalaries(Iterable<Employee> employees) {
    String headerFormat = "%-18s | %-18s | %-10s | %-22s | %15s%n";
    String rowFormat    = "%-18s | %-18s | %-10s | %-22s | %15.2f%n";
    int width = 98;

    System.out.println();
    System.out.printf(headerFormat, "First Name", "Last Name", "ID", "Department", "Salary");
    System.out.println("-".repeat(width));

    int count = 0;
    double totalSalary = 0.0;

    for (Employee employee : employees) {
        String departmentName = employee.getDepartment() != null
                ? safeText(employee.getDepartment().getName())
                : "Unassigned";

        Double rawSalary = employee.getSalary();
        double salary = rawSalary != null ? rawSalary : 0.0;
        totalSalary += salary;
        count++;

        System.out.printf(rowFormat,
                safeText(employee.getFirstName()),
                safeText(employee.getLastName()),
                employee.getId(),
                departmentName,
                salary);
    }

    System.out.println("-".repeat(width));
    if (count == 0) {
        System.out.println("(No employees found)");
    } else {
        System.out.printf("%-77s | %15.2f%n", "Total (" + count + ")", totalSalary);
    }
}

     private String safeText(String value) {
        return (value == null || value.isBlank()) ? "N/A" : value.trim();
    }

    public void getTotalSalaryExpensesByDepartment(String departmentName) {
        Department department = departmentRepository.findByNameIgnoreCase(departmentName);
        if (department == null) {
            System.out.println("Department not found.");
            return;
        }

        Iterable<Employee> employees = employeeRepository.findEmployeesByDepartmentId(department.getId());
        printEmployeesIncludingTheirSalaries(employees);
    }

   

}
