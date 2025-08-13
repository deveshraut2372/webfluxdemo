package com.devesh.springboor_webflux_demo.service.Impl;

import com.devesh.springboor_webflux_demo.Entity.Employee;
import com.devesh.springboor_webflux_demo.dto.EmployeeDto;
import com.devesh.springboor_webflux_demo.mapper.EmployeeMapper;
import com.devesh.springboor_webflux_demo.repository.EmployeeRepo;
import com.devesh.springboor_webflux_demo.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepo employeeRepo;

    @Override
    public Mono<EmployeeDto> saveEmployee(EmployeeDto employeeDto) {

        Employee employee=EmployeeMapper.maptoEmployee(employeeDto);
        Mono<Employee> saveEmployee=employeeRepo.save(employee);

        return saveEmployee.map(EmployeeMapper::maptoEmployeeDto);
    }

    @Override
    public Mono<EmployeeDto> getEmployee(String id) {
        System.out.println("  called here ");
        System.out.println( " id ="+id);
        Mono<Employee> employee=employeeRepo.findById(id);
        System.out.println(employee.toString());
        return employee.map(EmployeeMapper::maptoEmployeeDto);
    }

    @Override
    public Flux<EmployeeDto> getAllEmployees() {

        Flux<Employee> employeeFlux=employeeRepo.findAll();
        Flux<EmployeeDto> employeeDtoFlux=employeeFlux.map(employee -> EmployeeMapper.maptoEmployeeDto(employee));
        return employeeDtoFlux;
    }

    @Override
    public void deleteEmployee(String id) {
        employeeRepo.deleteById(id);
    }

    @Override
    public Mono<EmployeeDto> updateEmployee(EmployeeDto employeeDto, String id) {
        Employee employee=EmployeeMapper.maptoEmployee(employeeDto);
        employee.setId(id);
        Mono<Employee> employeeMono=employeeRepo.save(employee);
        return employeeMono.map(employee1 -> EmployeeMapper.maptoEmployeeDto(employee));
    }


}
