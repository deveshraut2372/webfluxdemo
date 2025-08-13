package com.devesh.springboor_webflux_demo.Controller;

import com.devesh.springboor_webflux_demo.dto.EmployeeDto;
import com.devesh.springboor_webflux_demo.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/employee")
@AllArgsConstructor
public class EmployeeController {


    private EmployeeService employeeService;


    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    public Mono<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeeDto)
    {
        return employeeService.saveEmployee(employeeDto);
    }

//    @GetMapping("{id}")
//    public Mono<EmployeeDto> getEmployee(@PathVariable("id") String id)
//    {
//        return employeeService.getEmployee(id);
//    }

    @GetMapping("{id}")
    @ResponseStatus(value = HttpStatus.OK)
    public Mono<EmployeeDto> getEmployee(@PathVariable("id") String id)
    {
        return employeeService.getEmployee(id);
    }

    @GetMapping("/getAllEmployees")
    @ResponseStatus(value = HttpStatus.OK)
    public Flux<EmployeeDto> getAllEmployees()
    {
        return employeeService.getAllEmployees();
    }


    @DeleteMapping("/deleteEmployee/{id}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteEmployee(@PathVariable("id") String id)
    {
        employeeService.deleteEmployee(id);
    }

    @PutMapping("/updateEmployee/{id}")
    @ResponseStatus(value = HttpStatus.OK)
    public Mono<EmployeeDto> updateEmployee(@RequestBody EmployeeDto employeeDto,@PathVariable("id") String id)
    {
        return employeeService.updateEmployee(employeeDto,id);
    }





}


