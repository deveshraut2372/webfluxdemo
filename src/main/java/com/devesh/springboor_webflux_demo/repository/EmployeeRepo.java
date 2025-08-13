package com.devesh.springboor_webflux_demo.repository;

import com.devesh.springboor_webflux_demo.Entity.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

public interface EmployeeRepo extends ReactiveCrudRepository<Employee,String> {
}
