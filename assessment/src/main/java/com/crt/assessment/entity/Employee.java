package com.crt.assessment.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    
    private double salary;
    
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
