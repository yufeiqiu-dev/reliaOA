package com.challenge.api;

import com.challenge.api.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
public class EmployeeServiceTest {
    
    @Autowired
    private EmployeeService employeeService;
    
    @Test
    void testGetEmployeesReturnEmptyList() {
        assertThat(employeeService.getEmployeeList().size()).isEqualTo(0);
    }
    
    @Test
    void testGetUnknownEmployee() {
        UUID uuid = UUID.randomUUID();
        assertThat(employeeService.getEmployee(uuid)).isEmpty();
    }
    
    @Test
    void testCreatingNullEmployee() {
        assertThatThrownBy(() -> employeeService.createEmployee(null))
                .isInstanceOf(ResponseStatusException.class);
    }
}
