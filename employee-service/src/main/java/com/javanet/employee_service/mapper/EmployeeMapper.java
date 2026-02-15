package com.javanet.employee_service.mapper;

import com.javanet.employee_service.dto.EmployeeRequest;
import com.javanet.employee_service.dto.EmployeeResponse;
import com.javanet.employee_service.entity.Employee;

public class EmployeeMapper {

    public static EmployeeResponse mapToEmployeeResponse(Employee employee) {
        EmployeeResponse response = new EmployeeResponse();
        response.setEmployeeId(employee.getEmployeeId());
        response.setName(employee.getName());
        response.setEmailId(employee.getEmailId());
        response.setDepartmentCode(employee.getDepartmentCode());
        return response;
    }

    public static Employee mapToEmployee(EmployeeRequest request){
        Employee employee= new Employee();
        employee.setName(request.getName());
        employee.setEmailId(request.getEmailId());
        employee.setDepartmentCode(request.getDepartmentCode());

        return employee;
    }

}
