package com.employee_mngment.app.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.employee_mngment.app.repository.WorkLogRepository;
import com.employee_mngment.app.repository.WorkLogSummary;
@Service
public class WorkLogService {
    private final WorkLogRepository workLogRepository;

    public WorkLogService(WorkLogRepository workLogRepository){
        this.workLogRepository = workLogRepository;
    }

    public Iterable<WorkLogSummary> getCurrentWorkLogs(){
        return workLogRepository.getCurrentLogs(LocalDate.now());
    }
    
    public void printCurrentWorkLogs() {
        Iterable<WorkLogSummary> logs = workLogRepository.getCurrentLogs(LocalDate.now());

        String rowFormat = "%-15s %-15s %-12s %6s%n";
        String line = "-".repeat(51);
        BigDecimal totalHours = BigDecimal.ZERO;
        int count = 0;

        System.out.println();
        System.out.println("Work Logs");
        System.out.println(line);
        System.out.printf(rowFormat, "First Name", "Last Name", "Date", "Hours");
        System.out.println(line);

        for (WorkLogSummary log : logs) {
            System.out.printf(rowFormat,
                    log.getFirstName(),
                    log.getLastName(),
                    log.getWorkDate(),
                    log.getHoursWorked());
            totalHours = totalHours.add(log.getHoursWorked());
            count++;
        }

        if (count == 0) {
            System.out.println("No work logs found.");
        } else {
            System.out.println(line);
            System.out.printf("%-43s %6s%n", "Total (" + count + " entries)", totalHours);
        }
        System.out.println();
    }

    public void printCurrentWorkLogs(Long departmentId) {
        Iterable<WorkLogSummary> logs = workLogRepository.getCurrentLogsByDepartment(LocalDate.now(), departmentId);

        String rowFormat = "%-15s %-15s %-12s %6s%n";
        String line = "-".repeat(51);
        BigDecimal totalHours = BigDecimal.ZERO;
        int count = 0;

        System.out.println();
        System.out.println("Work Logs");
        System.out.println(line);
        System.out.printf(rowFormat, "First Name", "Last Name", "Date", "Hours");
        System.out.println(line);

        for (WorkLogSummary log : logs) {
            System.out.printf(rowFormat,
                    log.getFirstName(),
                    log.getLastName(),
                    log.getWorkDate(),
                    log.getHoursWorked());
            totalHours = totalHours.add(log.getHoursWorked());
            count++;
        }

        if (count == 0) {
            System.out.println("No work logs found.");
        } else {
            System.out.println(line);
            System.out.printf("%-43s %6s%n", "Total (" + count + " entries)", totalHours);
        }
        System.out.println();
    }
}
