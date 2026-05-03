package com.hussain.practice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import com.hussain.practice.Employee;

import java.util.ArrayList;
import java.util.List;
@Slf4j
@RestController
public class EmployeeController {


     @Autowired
     private EmployeeService employeeService;



    @GetMapping("/employee")
    public List<Employee> getEmployee() {
        return employeeService.getEmployees();
    }

    @GetMapping ("/employee/{id}")
    public Employee fetchEmployee(@PathVariable Long id) throws Exception {
        return employeeService.fetchEmployeeById(id);

    }

    @PostMapping("/employee")
    public void createEmployee(@RequestBody List<Employee> request) throws Exception {
        employeeService.createEmployee(request);

    }

}
