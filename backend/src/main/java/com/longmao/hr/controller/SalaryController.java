package com.longmao.hr.controller;

import com.longmao.hr.entity.Salary;
import com.longmao.hr.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/salaries")
public class SalaryController {
    @Autowired
    private SalaryService salaryService;

    @GetMapping("/employee/{employeeId}")
    public List<Salary> getByEmployee(@PathVariable Long employeeId) {
        return salaryService.getSalariesByEmployeeId(employeeId);
    }

    @PostMapping
    public Salary save(@RequestBody Salary salary) {
        return salaryService.saveSalary(salary);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        salaryService.deleteSalary(id);
    }
}
