package com.devesh.springboor_webflux_demo.service;

import com.devesh.springboor_webflux_demo.Entity.Employee;
import com.devesh.springboor_webflux_demo.dto.EmployeeDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface EmployeeService {

    Mono<EmployeeDto> saveEmployee(EmployeeDto employeeDto);

    Mono<EmployeeDto> getEmployee(String id);

    Flux<EmployeeDto> getAllEmployees();

    void deleteEmployee(String id);

    Mono<EmployeeDto> updateEmployee(EmployeeDto employeeDto,String id);


}

