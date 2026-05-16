package com.longmao.hr.repository;

import com.longmao.hr.entity.BackgroundCheck;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BackgroundCheckRepository extends JpaRepository<BackgroundCheck, Long> {
    List<BackgroundCheck> findByEmployeeId(Long employeeId);
}
