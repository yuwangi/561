package com.longmao.hr.service;

import com.longmao.hr.entity.BackgroundCheck;
import com.longmao.hr.repository.BackgroundCheckRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BackgroundCheckService {
    @Autowired
    private BackgroundCheckRepository backgroundCheckRepository;

    public List<BackgroundCheck> getChecksByEmployeeId(Long employeeId) {
        return backgroundCheckRepository.findByEmployeeId(employeeId);
    }

    public BackgroundCheck saveCheck(BackgroundCheck check) {
        return backgroundCheckRepository.save(check);
    }

    public void deleteCheck(Long id) {
        backgroundCheckRepository.deleteById(id);
    }
}
