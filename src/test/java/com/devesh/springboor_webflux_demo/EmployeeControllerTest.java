package com.devesh.springboor_webflux_demo;

import com.devesh.springboor_webflux_demo.Entity.Employee;
import com.devesh.springboor_webflux_demo.dto.EmployeeDto;
import com.devesh.springboor_webflux_demo.repository.EmployeeRepo;
import com.devesh.springboor_webflux_demo.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import javax.print.attribute.standard.Media;
import java.util.Collections;


//  integration  testing
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class EmployeeControllerTest {


    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private WebTestClient webTestClient;


    @Autowired
    private EmployeeRepo employeeRepo;


    @BeforeEach
    public void deleteAll()
    {
        System.out.println(" Before Each test ");
        employeeRepo.deleteAll().subscribe();
    }

    @Test
    public void testSaveEmployee()
    {

        EmployeeDto employeeDto=new EmployeeDto();
        employeeDto.setFirstName("abcd");
        employeeDto.setLastName("efgh");
        employeeDto.setEmail("hijk@gmail.com");

        webTestClient.post()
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

//        u,c,a,b,ex,es,eb,cu,js;

    }


    @Test
    public  void getEmployee()
    {

        EmployeeDto employeeDto=new EmployeeDto();
        employeeDto.setFirstName("abcd");
        employeeDto.setLastName("abcd");
        employeeDto.setEmail("abcd@gmail.com");

        EmployeeDto saveEmployee=employeeService.saveEmployee(employeeDto).block();

        webTestClient.get()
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
        webTestClient.get()
                .uri("/api/employee/getAllEmployees")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(EmployeeDto.class)
                .consumeWith(System.out::println);

    }

    @Test
    public  void updatEmployee()
    {
        EmployeeDto employeeDto=new EmployeeDto();
        employeeDto.setFirstName("abcd");
        employeeDto.setLastName("abcd");
        employeeDto.setEmail("abcd@gmail.com");

        EmployeeDto saveEmployee=employeeService.saveEmployee(employeeDto).block();

        EmployeeDto updateEmployee=new EmployeeDto();
        updateEmployee.setFirstName("efgh");
        updateEmployee.setLastName("efgh");
        updateEmployee.setEmail("efgh@gmail.com");

        webTestClient.put()
                .uri("/api/employee/{id}",Collections.singletonMap("id",saveEmployee.getId()))
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .body(Mono.just(updateEmployee),EmployeeDto.class)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .consumeWith(System.out::println)
                .jsonPath("$.firstName").isEqualTo(updateEmployee.getFirstName())
                .jsonPath("$.lastName").isEqualTo(updateEmployee.getLastName())
                .jsonPath("$.email").isEqualTo(updateEmployee.getEmail())
                .jsonPath("$.id").isEqualTo(saveEmployee.getId());

    }


    @Test
    public void deleteEmployee()
    {
        EmployeeDto employeeDto=new EmployeeDto();

        employeeDto.setEmail("ab@gmail.com");
        employeeDto.setFirstName("ab");
        employeeDto.setLastName("cd");

        EmployeeDto saveEmployee=employeeService.saveEmployee(employeeDto).block();

        webTestClient.delete()
                .uri("/api/employee/deleteEmployee/{id}",Collections.singletonMap("id",saveEmployee.getId()))
                .exchange()
                .expectStatus().isNoContent()
                .expectBody()
                .consumeWith(System.out::println);
    }






}
