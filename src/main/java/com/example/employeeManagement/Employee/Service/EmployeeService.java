package com.example.employeeManagement.Employee.Service;

import com.example.employeeManagement.Employee.DTO.EmployeeDTO;
import com.example.employeeManagement.Employee.Model.Employee;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {

    EmployeeDTO createEmployee(EmployeeDTO dto);
    List<EmployeeDTO> getAllEmployees(Pageable pageable);
    List<EmployeeDTO> getAllbyonce();

}
