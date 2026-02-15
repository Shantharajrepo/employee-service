package com.javanet.employee_service.service;

import com.javanet.employee_service.dto.DepartmentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "DEPARTMENT-SERVICE",path = "/api/department")
public interface DepartmentApiClient {

    @GetMapping("/{department-code}")
    DepartmentResponse get(@PathVariable("department-code") String code);
}
