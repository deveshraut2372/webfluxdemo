package com.devesh.springboor_webflux_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class EmployeeDto
{
    private String id;

    private String firstName;

    private String lastName;

    private String email;

}
