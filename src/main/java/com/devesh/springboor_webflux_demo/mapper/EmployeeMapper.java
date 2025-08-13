package com.devesh.springboor_webflux_demo.mapper;

import com.devesh.springboor_webflux_demo.Entity.Employee;
import com.devesh.springboor_webflux_demo.dto.EmployeeDto;
import org.springframework.stereotype.Service;

@Service
public class EmployeeMapper {


    public static Employee maptoEmployee(EmployeeDto employeeDto)
    {
        return new Employee(employeeDto.getId(),employeeDto.getFirstName(),employeeDto.getLastName(),employeeDto.getEmail());
    }

    public static EmployeeDto maptoEmployeeDto(Employee employee)
    {
        return new EmployeeDto(employee.getId(),employee.getFirstName(),employee.getLastName(),employee.getEmail());
    }
}
