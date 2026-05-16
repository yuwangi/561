package com.longmao.hr.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "salaries")
public class Salary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(name = "salary_month", nullable = false)
    private String salaryMonth; // e.g., "2023-10"

    private BigDecimal basicSalary;
    private BigDecimal bonus;
    private BigDecimal tax;
    private BigDecimal netSalary;
}
