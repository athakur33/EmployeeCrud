package com.example.employeeManagement.Employee.Service;

import com.example.employeeManagement.Employee.DTO.EmployeeDTO;
import com.example.employeeManagement.Employee.Model.Employee;
import com.example.employeeManagement.Employee.Repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@Slf4j
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    private EmployeeRepository repo;
    private ModelMapper mapper;

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        log.info("Converting the DTO to Employee Object");
        Employee map = mapper.map(dto, Employee.class);
        log.info("saving the employee to DB");
        Employee save = repo.save(map);
        log.info("converting the entity to DYO and return");
        EmployeeDTO dtoObject = mapper.map(save, EmployeeDTO.class);
        return dtoObject;
    }

    @Override
    public List<EmployeeDTO> getAllEmployees(Pageable pageable) {
        log.info("We are gettoing the pageable instance from the controller");
        List<Employee> allEmplyee = repo.findAll(pageable).getContent();
        log.info("we need to add getContent because pageable retruns list of parges that we need to store");
        log.info("Convert the entity oject to DTO");
        List<EmployeeDTO> collect = allEmplyee.stream()
                .map(e -> mapper.map(e, EmployeeDTO.class))
                .collect(Collectors.toList());
        return collect;
    }

    @Override
    public List<EmployeeDTO> getAllbyonce() {
        List<Employee> all = repo.findAll();
        List<EmployeeDTO> collect = all.stream().map(d -> mapper.map(d, EmployeeDTO.class))
                .collect(Collectors.toList());
        return collect;
    }
}
