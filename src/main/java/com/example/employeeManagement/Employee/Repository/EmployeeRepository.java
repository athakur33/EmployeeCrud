package com.example.employeeManagement.Employee.Repository;

import com.example.employeeManagement.Employee.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
