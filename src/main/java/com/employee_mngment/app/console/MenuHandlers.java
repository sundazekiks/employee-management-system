package com.employee_mngment.app.console;
import java.util.Scanner;

import org.springframework.stereotype.Component;

import com.employee_mngment.app.model.Department;
import com.employee_mngment.app.model.Employee;
import com.employee_mngment.app.service.DepartmentService;
import com.employee_mngment.app.service.EmployeeService;
import com.employee_mngment.app.service.WorkLogService;
@Component
public class MenuHandlers {

    private final DepartmentService departmentService;
    private final EmployeeService employeeService;
    private final WorkLogService workLogService;
    private final Scanner scanner;
    
    public MenuHandlers(DepartmentService departmentService, EmployeeService employeeService, WorkLogService workLogService) {
        this.departmentService = departmentService;
        this.employeeService = employeeService;
        this.scanner = new Scanner(System.in);
        this.workLogService = workLogService;
    }

    
    

    public void handleListDepartments() {
        System.out.println("\n=== Departments ===");
        Iterable<Department> departments = departmentService.getAllDepartments();

        String format = "%-25s | %-10s%n";
        System.out.printf(format, "Department", "ID");
        System.out.println("-".repeat(38));

        int count = 0;
        for (Department department : departments) {
            System.out.printf(format,
                    safeText(department.getName()),
                    department.getId());
            count++;
        }

        if (count == 0) {
            System.out.println("(No departments found)");
        }
        System.out.println("Total: " + count);
    }

    public void handleListEmployees() {
        System.out.println("\n=== Employees ===");
        Iterable<Employee> employees = employeeService.getAllEmployees();

        String format = "%-18s | %-18s | %-10s | %-22s%n";
        System.out.printf(format, "First Name", "Last Name", "ID", "Department");
        System.out.println("-".repeat(77));

        int count = 0;
        for (Employee employee : employees) {
            String departmentName = employee.getDepartment() != null
                    ? safeText(employee.getDepartment().getName())
                    : "Unassigned";

            System.out.printf(format,
                    safeText(employee.getFirstName()),
                    safeText(employee.getLastName()),
                    employee.getId(),
                    departmentName);
            count++;
        }

        if (count == 0) {
            System.out.println("(No employees found)");
        }
        System.out.println("Total: " + count);
    }

    public void handleListEmployeesByDepartment(String departmentName) {
        System.out.println("\n=== Employees in Department: " + departmentName + " ===");
        Department department = departmentService.getDepartmentByName(departmentName);

        if (department == null) {
            System.out.println("Department not found.");
            return;
        }

        employeeService.getEmployeesByDepartmentId(department.getId());
    }

    public void handleAddDepartment() {
        System.out.println("\n=== Add Department ===");
        Department newDepartment = departmentService.AddDepartment();

        if (newDepartment == null) {
            System.out.println("[!] Department was not added.");
            return;
        }

        System.out.printf("[OK] Added department '%s' (ID: %s)%n",
                safeText(newDepartment.getName()),
                newDepartment.getId());
    }

    private String safeText(String value) {
        return (value == null || value.isBlank()) ? "N/A" : value.trim();
    }
    public  void handleEditDepartment() {
        System.out.println("Editing department...");
        
        MenuHandlers menuHandlers = new MenuHandlers(departmentService, employeeService, workLogService);
        menuHandlers.handleListDepartments();
        System.out.print("Enter the ID of the department to edit: ");
        long departmentId = scanner.nextLong();
        Department department = departmentService.getDepartmentById(departmentId);
        if (department == null) {
            System.out.println("Department not found.");
            return;
        }
        departmentService.editDepartment(department);
    }
    public  void handleAddEmployee() {
        System.out.println("Adding employee...");
        employeeService.saveEmployee();
    }
    public  void handleEditEmployee() {
        System.out.println("Editing employee...");
        MenuHandlers menuHandlers = new MenuHandlers(departmentService, employeeService, workLogService);
        menuHandlers.handleListEmployees();
        System.out.print("Enter the ID of the employee to edit: ");
        long employeeId = scanner.nextLong();
        Employee employee = employeeService.getEmployeeById(employeeId);
        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }
        employeeService.editEmployee(employee);
    }
    public  void handleDepartmentSalaryExpenses() {
        System.out.println("Calculating department salary expenses...");
        departmentService.getAllDepartmentTotalSalaries();

    }
    public void handleDepartmentSalaryExpenses (String departmentName) {
        System.out.println("Listing employees by department: " + departmentName);
        employeeService.getTotalSalaryExpensesByDepartment(departmentName);
    }

    public  void handleLogWorkHours() {
        System.err.println(" ");
        
        System.err.println("All Employess: ");
        handleListEmployees();
        
        workLogService.printCurrentWorkLogs();
    }


    public void handleWorkLogsDisplayByDepartment(String deparmentName){
        Department department = departmentService.getDepartmentByName(deparmentName);

        if (department == null) {
            System.out.println("Department not found.");
            return;
        }
        System.out.println("\n"+department.getName().toUpperCase()+ " Members" + "\n");
        employeeService.getEmployeesByDepartmentId(department.getId());

        workLogService.printCurrentWorkLogs(department.getId());
    }
}
