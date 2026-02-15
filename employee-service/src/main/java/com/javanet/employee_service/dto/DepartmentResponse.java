package com.javanet.employee_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentResponse {

    private Long departmentId;
    private String departmentName;
    private String departmentLocation;
    private String departmentCode;
}