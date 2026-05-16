package com.longmao.hr.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "background_checks")
public class BackgroundCheck {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private LocalDate checkDate;
    
    @Column(nullable = false)
    private String status; // PASSED, FAILED, PENDING

    @Column(columnDefinition = "TEXT")
    private String reportContent;

    private String riskLevel; // LOW, MEDIUM, HIGH
}
