package com.example.employeeManagement.Employee.Controller;

import com.example.employeeManagement.Employee.DTO.EmployeeDTO;
import com.example.employeeManagement.Employee.Service.EmployeeService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
@AllArgsConstructor
@Slf4j
public class EmployeeController {

    private EmployeeService service;

    @PostMapping
    //http://localhost:8081/api/v1/employee
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO dto){
        log.info("Calling the service layer");
        EmployeeDTO employee = service.createEmployee(dto);
        return new ResponseEntity<>(employee, HttpStatus.CREATED);

    }

    @GetMapping("/all")
    public ResponseEntity<List<EmployeeDTO>> getAllbyOnce(){

        List<EmployeeDTO> allbyonce = service.getAllbyonce();
        return ResponseEntity.ok(allbyonce);
    }

    @GetMapping
    //http://localhost:8081/api/v1/employee
    //http://localhost:8081/api/v1/employee?pageNo=4&pageSize=3
    public ResponseEntity<List<EmployeeDTO>> getAlldetails(@RequestParam int pageNo,
                                                           @RequestParam int pageSize){
        log.info("Introducing pagenation to find all using instance of Pageable interface ");
        List<EmployeeDTO> allEmployees = service.getAllEmployees(PageRequest.of(pageNo-1,pageSize));
        log.info("We are writing pageNo -1 since we want to start getting values from page 0");
        return ResponseEntity.ok(allEmployees);
    }

    @GetMapping("/sort")
    //http://localhost:8081/api/v1/employee/sort?pageNo=1&pageSize=4&sortBy=salary&sortDir=DSC
    public ResponseEntity<List<EmployeeDTO>> getAlldetailssort(@RequestParam int pageNo,
                                                           @RequestParam int pageSize,
                                                               @RequestParam String sortBy,
                                                               @RequestParam String sortDir){

        Sort sort = null;
        if(sortDir.equalsIgnoreCase("ASC"))
        {
            sort = Sort.by(sortBy).ascending();
        }
        else
        {
            sort = Sort.by(sortBy).descending();
        }
        log.info("Introducing pagenation to find all using instance of Pageable interface and sorting them as per fields ");
        List<EmployeeDTO> allEmployees = service
                .getAllEmployees(PageRequest.of(pageNo-1,pageSize,sort));
        log.info("We are writing pageNo -1 since we want to start getting values from page 0");
        return ResponseEntity.ok(allEmployees);
    }

    @GetMapping("/search")
    //http://localhost:8081/api/v1/employee/sort?pageNo=1&pageSize=4&sortBy=salary&sortDir=DSC
    public ResponseEntity<List<EmployeeDTO>> getAlldetailssortsearrch(@RequestParam int pageNo,
                                                               @RequestParam int pageSize,
                                                               @RequestParam String sortBy,
                                                               @RequestParam String sortDir,
                                                               @RequestParam(required = false) String search){

        Sort sort = null;
        if(sortDir.equalsIgnoreCase("ASC"))
        {
            sort = Sort.by(sortBy).ascending();
        }
        else
        {
            sort = Sort.by(sortBy).descending();
        }
        log.info("Introducing pagenation to find all using instance of Pageable interface and sorting them as per fields ");
        List<EmployeeDTO> allEmployees = service
                .getAllEmployees(PageRequest.of(pageNo-1,pageSize,sort));
        log.info("We are writing pageNo -1 since we want to start getting values from page 0");
        return ResponseEntity.ok(allEmployees);
    }


}
