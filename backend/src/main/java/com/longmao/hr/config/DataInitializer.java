package com.longmao.hr.config;

import com.longmao.hr.entity.BackgroundCheck;
import com.longmao.hr.entity.Employee;
import com.longmao.hr.entity.Salary;
import com.longmao.hr.repository.BackgroundCheckRepository;
import com.longmao.hr.repository.EmployeeRepository;
import com.longmao.hr.repository.SalaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private SalaryRepository salaryRepository;

    @Autowired
    private BackgroundCheckRepository backgroundCheckRepository;

    @Override
    public void run(String... args) throws Exception {
        if (employeeRepository.count() == 0) {
            Employee emp1 = new Employee();
            emp1.setName("张三");
            emp1.setIdCard("110101199001011234");
            emp1.setPhone("13800000001");
            emp1.setDepartment("研发部");
            emp1.setPosition("高级工程师");
            emp1.setEntryDate(LocalDate.of(2020, 1, 1));
            employeeRepository.save(emp1);

            Employee emp2 = new Employee();
            emp2.setName("李四");
            emp2.setIdCard("110101199505055678");
            emp2.setPhone("13800000002");
            emp2.setDepartment("人事部");
            emp2.setPosition("HRBP");
            emp2.setEntryDate(LocalDate.of(2021, 6, 15));
            employeeRepository.save(emp2);

            // Seed Salary
            Salary s1 = new Salary();
            s1.setEmployee(emp1);
            s1.setSalaryMonth("2023-10");
            s1.setBasicSalary(new BigDecimal("20000.00"));
            s1.setBonus(new BigDecimal("5000.00"));
            s1.setTax(new BigDecimal("2500.00"));
            s1.setNetSalary(new BigDecimal("22500.00"));
            salaryRepository.save(s1);

            // Seed Background Check
            BackgroundCheck bc1 = new BackgroundCheck();
            bc1.setEmployee(emp1);
            bc1.setCheckDate(LocalDate.now());
            bc1.setStatus("PASSED");
            bc1.setRiskLevel("LOW");
            bc1.setReportContent("过往工作经历真实，无违规记录。");
            backgroundCheckRepository.save(bc1);
        }
    }
}
