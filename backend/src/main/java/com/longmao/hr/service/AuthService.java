package com.longmao.hr.service;

import com.longmao.hr.dto.LoginRequest;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    public Map<String, Object> login(LoginRequest request) {
        if ("admin".equals(request.getUsername()) && "123456".equals(request.getPassword())) {
            Map<String, Object> response = new HashMap<>();
            response.put("token", "fake-jwt-token-for-demo");
            response.put("username", "admin");
            response.put("role", "ADMIN");
            return response;
        }
        throw new RuntimeException("用户名或密码错误");
    }
}
