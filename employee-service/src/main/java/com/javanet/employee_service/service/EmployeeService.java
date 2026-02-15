package com.javanet.employee_service.service;

import com.javanet.employee_service.dto.DepartmentResponse;
import com.javanet.employee_service.dto.EmployeeRequest;
import com.javanet.employee_service.dto.EmployeeResponse;
import com.javanet.employee_service.entity.Employee;
import com.javanet.employee_service.mapper.EmployeeMapper;
import com.javanet.employee_service.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeRepository employeeRepository;

//    @Autowired
//    private RestTemplate restTemplate;

//    @Autowired
//    private WebClient webClient;

    @Autowired
    private DepartmentApiClient departmentApiClient;

    public EmployeeResponse save(@RequestBody EmployeeRequest request){

        Employee save = EmployeeMapper.mapToEmployee(request);

        Employee save1 = employeeRepository.save(save);

        EmployeeResponse response = EmployeeMapper.mapToEmployeeResponse(save1);

        return response;

    }


    public EmployeeResponse get(Long empId){
        Employee byemployeeId = employeeRepository.findByEmployeeId(empId);

        EmployeeResponse response = EmployeeMapper.mapToEmployeeResponse(byemployeeId);

//        1. using Rest Template
//        ResponseEntity<DepartmentResponse> departmentResponse = restTemplate.getForEntity("http://localhost:8080/api/department/" + response.getDepartmentCode(),
//                DepartmentResponse.class);
//        System.out.println(departmentResponse.getBody().getDepartmentName());

        //2. using web client
//        DepartmentResponse departmentResponse = webClient.get()
//                .uri("http://localhost:8080/api/department/" + response.getDepartmentCode())
//                .retrieve()
//                .bodyToMono(DepartmentResponse.class)
//                .block();
//        System.out.println(departmentResponse.getDepartmentName());

        //3. using feign client

        DepartmentResponse departmentResponse = departmentApiClient.get(response.getDepartmentCode());

        log.info("department Response"+departmentResponse);

        System.out.println(departmentResponse.getDepartmentName());


        return response;

    }
}
