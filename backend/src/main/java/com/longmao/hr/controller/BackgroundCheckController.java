package com.longmao.hr.controller;

import com.longmao.hr.entity.BackgroundCheck;
import com.longmao.hr.service.BackgroundCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/background-checks")
public class BackgroundCheckController {
    @Autowired
    private BackgroundCheckService backgroundCheckService;

    @GetMapping("/employee/{employeeId}")
    public List<BackgroundCheck> getByEmployee(@PathVariable Long employeeId) {
        return backgroundCheckService.getChecksByEmployeeId(employeeId);
    }

    @PostMapping
    public BackgroundCheck save(@RequestBody BackgroundCheck check) {
        return backgroundCheckService.saveCheck(check);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        backgroundCheckService.deleteCheck(id);
    }
}
