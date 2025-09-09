package com.challenge.api.service;

import com.challenge.api.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeService {
    /*
        A list of employees
        Initializing this as empty arraylist because we don't have a persistence layer
     */
    private final List<Employee> employeeList = new ArrayList<>();
    
    /*
        Return a list of employees
     */
    public List<Employee> getEmployeeList() {
        return employeeList;
    }
    
    /*
        Return the employee with matching UUID
     */
    public Optional<Employee> getEmployee(UUID employeeId) {
        return employeeList.stream()
                .filter(employee -> 
                        employee.getUuid().equals(employeeId))
                .findFirst();
    }
    
    /*
        Create the employee and save it into the employee list
        Assuming that we are creating UUID for our users
     */
    public Employee createEmployee(Employee employee) {
        // Setting the UUID for the newly created employee
        // Note: since this is randomly generated there is a very small chance (extremely close to zero) of generating the same UUID
        employee.setUuid(UUID.randomUUID());
        employeeList.add(employee);
        return employee;
    }
}