package com.devesh.springboor_webflux_demo;

import com.devesh.springboor_webflux_demo.dto.EmployeeDto;
import com.devesh.springboor_webflux_demo.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.util.Collections;

@SpringBootTest(webEnvironment= SpringBootTest.WebEnvironment.RANDOM_PORT)
public class EmployeeControllerTests {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private WebTestClient webtestClient;

    @Test
    public void EmployeeCreate()
    {
        EmployeeDto employeeDto=new EmployeeDto(null,"devesh","raut","devesh@gmail.com");

        webtestClient.post()
                .uri("/api/employee")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .body(Mono.just(employeeDto),EmployeeDto.class)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .consumeWith(System.out::println)
                .jsonPath("$.firstName").isEqualTo(employeeDto.getFirstName())
                .jsonPath("$.lastName").isEqualTo(employeeDto.getLastName())
                .jsonPath("$.email").isEqualTo(employeeDto.getEmail());

    }

    @Test
    public  void getEmployee()
    {

        EmployeeDto employeeDto=new EmployeeDto();
        employeeDto.setFirstName("abcd");
        employeeDto.setLastName("abcd");
        employeeDto.setEmail("abcd@gmail.com");

        EmployeeDto saveEmployee=employeeService.saveEmployee(employeeDto).block();

        webtestClient.get()
                .uri("/api/employee/{id}", Collections.singletonMap("id",saveEmployee.getId()))
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .consumeWith(System.out::println)
                .jsonPath("$.id").isEqualTo(saveEmployee.getId())
                .jsonPath("$.firstName").isEqualTo(employeeDto.getFirstName())
                .jsonPath("$.lastName").isEqualTo(employeeDto.getLastName())
                .jsonPath("$.email").isEqualTo(employeeDto.getEmail());
    }


    @Test
    public void getAllEmployees()
    {
        webtestClient.get()
                .uri("/api/employee/getAllEmployees")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(EmployeeDto.class)
                .consumeWith(System.out::println);

    }

}


