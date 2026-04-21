package com.session11.bai3.controller;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

// Đánh dấu đây là một Controller trả về dữ liệu (JSON)
@RestController


// Định nghĩa đường dẫn gốc cho các API trong class này
@RequestMapping("/api/hospital")
public class HospitalInfoController {
    // Đọc thông tin từ file application.properties bằng @Value
    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    @Value("${hospital.db.ip}")
    private String dbIp;

    /**
     * API lấy thông tin chung của bệnh viện
     * Đường dẫn: GET http://localhost:8080/api/hospital/info
     */
    @GetMapping("/info")
    public Map<String, String> getHospitalInfo() {
        Map<String, String> info = new HashMap<>();
        info.put("hospitalName", hospitalName);
        info.put("hotline", hospitalHotline);
        info.put("databaseIP", dbIp);
        info.put("status", "System is running on Embedded Tomcat");

        return info; // Spring Boot sẽ tự động chuyển Map này thành JSON nhờ thư viện Jackson
    }

    /**
     * API kiểm tra nhanh tên bệnh viện
     * Đường dẫn: GET http://localhost:8080/api/hospital/name
     */
    @GetMapping("/name")
    public String getHospitalName() {
        return "Chào mừng đến với: " + hospitalName;
    }
}
