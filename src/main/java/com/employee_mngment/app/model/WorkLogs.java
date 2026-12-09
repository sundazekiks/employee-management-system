package com.employee_mngment.app.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Table (name="work_logs")
@Entity 
public class WorkLogs {

    public WorkLogs(){

    }

    @Id 
    @GeneratedValue (strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne (fetch=FetchType.LAZY)
    @JoinColumn (name="employee_id", nullable=true)
    private Employee employee;

    
    @Column(name="work_date")
    private LocalDate workDate;

    @PrePersist
    void onCreate() {
        if (workDate == null) {
            workDate = LocalDate.now();
        }
    }
     
    @Column(name = "hours_worked", nullable = false, precision = 4, scale = 2)
    private BigDecimal hoursWorked;

    @CreationTimestamp 
    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;

    // Getters and setters
    public Long getId() {return id;}

    public Employee getEmployee() { return employee;}
    public void setEmployee(Employee employee) {this.employee = employee;}

    public LocalDate getWorkDate() { return workDate;}
    public void setWorkDate (LocalDate workDate) {this.workDate = workDate;}
    public BigDecimal getHoursWorked() { return hoursWorked;}
    public void setHoursWorked(BigDecimal hours) { this.hoursWorked = hours;}

    public LocalDateTime getCreatedAt() { return createdAt;}


}
