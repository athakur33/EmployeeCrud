package com.example.employeeManagement.Employee.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmployeeDTO {

    private Integer id;
    private String firstName;
    private String lastName;
    private String emailId;
    private Integer age;
    private Double salary;
    private String Department;
}
