package com.employee_mngment.app.console;

import org.springframework.stereotype.Component;

@Component 
public class ConsoleRunner {
    private final MenuHandlers menuHandlers;
    
    public ConsoleRunner(MenuHandlers menuHandlers) {
        this.menuHandlers = menuHandlers;   
    }

    public static void Menu() {
        System.out.println("""

                ===== Employee Management System =====


                1. List departments (with head counts)
                2. List employees ARGS: [department name] (optional)
                3. Add department 
                4. Edit department
                5. Add employee
                6. Edit employee
                7. Department salary expenses ARGS: [department name]
                8. Log work hours
                0. Exit""" 
        );
    }
    public void run() {
        ConsoleRunner.Menu();

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("> ");
        while (scanner.hasNextLine()) {
            
            String input = scanner.nextLine();
            String menuOption = input.split(" ")[0]; // Get the first word as the menu option
            input = input.substring(menuOption.length()).trim(); // Get the rest of the input after the menu option
            
            switch (menuOption) {
                case "1" -> menuHandlers.handleListDepartments();
                case "2" -> {
                    if (input.isEmpty()) {
                        menuHandlers.handleListEmployees();
                    }  else {
                        menuHandlers.handleListEmployeesByDepartment(input);
                    }
                    
                }
                case "3" -> menuHandlers.handleAddDepartment();
                case "4" -> menuHandlers.handleEditDepartment();
                case "5" -> menuHandlers.handleAddEmployee();
                case "6" -> menuHandlers.handleEditEmployee();
                case "7" -> {
                    if (input.isEmpty()) {
                    menuHandlers.handleDepartmentSalaryExpenses();
                    } else {
                        menuHandlers.handleDepartmentSalaryExpenses(input);
                    }
                }
                case "8" -> {
                    if (input.isEmpty()) {
                        menuHandlers.handleLogWorkHours();
                    } else {
                        menuHandlers.handleWorkLogsDisplayByDepartment(input);
                    }
                }
                case "0", "exit" -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
            
            ConsoleRunner.Menu();
            System.out.print("> ");
        }
        scanner.close();
    }
}
