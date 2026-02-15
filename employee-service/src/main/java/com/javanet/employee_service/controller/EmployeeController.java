package com.javanet.employee_service.controller;

import com.javanet.employee_service.dto.EmployeeRequest;
import com.javanet.employee_service.dto.EmployeeResponse;
import com.javanet.employee_service.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/save/employee")
    public ResponseEntity<EmployeeResponse> save(@RequestBody EmployeeRequest request){
        EmployeeResponse save = employeeService.save(request);

        return new ResponseEntity<>(save, HttpStatus.CREATED);
    }

    @GetMapping("/{emp-id}")
    public ResponseEntity<EmployeeResponse> get(@PathVariable("emp-id") Long empId){
        EmployeeResponse response = employeeService.get(empId);

        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
