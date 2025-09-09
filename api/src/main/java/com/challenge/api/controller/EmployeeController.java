package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.challenge.api.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * Fill in the missing aspects of this Spring Web REST Controller. Don't forget to add a Service layer.
 */
@RestController
@RequestMapping("/api/v1/employee")
@Slf4j
public class EmployeeController {
    
    @Autowired
    EmployeeService employeeService;
    
    private ObjectMapper objectMapper;
    
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
        this.objectMapper = new ObjectMapper();
    }
    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee models as necessary.
     * @return One or more Employees.
     */
    @GetMapping
    public List<Employee> getAllEmployees() {
        List<Employee> employeeList = this.employeeService.getEmployeeList();
        if (employeeList == null) {
            log.error("EmployeeList is null!");
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Employee list is not initialized!");
        }
        
        if (employeeList.size() == 0) {
            log.error("EmployeeList is empty!");
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No employees found in the system!");
        }

        return employeeList;
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee model as necessary.
     * @param uuid Employee UUID
     * @return Requested Employee if exists
     */
    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(UUID uuid) {
        Optional<Employee> employee = this.employeeService.getEmployee(uuid);
        return employee.orElseThrow(
                () -> {
                    log.error("Employee {} not found", uuid);
                    return new ResponseStatusException(HttpStatus.NOT_FOUND);
                }
        );
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer.
     * @param requestBody hint!
     * @return Newly created Employee
     */
    @PostMapping
    public Employee createEmployee(Object requestBody) {
        // Using object mapper to map the requestBody to the Employee model
        try {
            Employee newEmployee = objectMapper.convertValue(requestBody, Employee.class);
            // - TODO - Check for more required fields, since they are not explicitly mentioned in the model, I am only checking a few
            // Check for required fields: email, name
            if (newEmployee.getEmail() == null) {
                log.error("[Create Emplyee Request Error]: Email field is null!");
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
            }

            if (newEmployee.getFirstName() == null || newEmployee.getLastName() == null) {
                log.error("[Create Emplyee Request Error]: First name or last name is null!");
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
            }
            return this.employeeService.createEmployee(newEmployee);
        } catch (Exception exception) {
            log.error("Exception when trying to create employee", exception);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        
    }
}
