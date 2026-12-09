package com.employee_mngment.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name = "department")
@Entity 
public class Department {

    public Department() {
        // Default constructor for JPA
    }

    @Id 
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;
    private String name;


    @Override 
    public String toString() {
        return "Department [id=" + id + ", name=" + name + "]";
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
