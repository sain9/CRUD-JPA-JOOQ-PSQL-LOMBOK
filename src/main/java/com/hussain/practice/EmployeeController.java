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

     private List<Employee> employeeList = new ArrayList<>();

     @Autowired
     private EmployeeService employeeService;

//    @Autowired
//    private Employee employee;

    @GetMapping("/employee")
    public List<Employee> getEmployee() {
        return employeeService.getEmployees();
    }

    @GetMapping ("/employee/{id}")
    public Employee fetchEmployee(@PathVariable Long id) throws Exception {
        return employeeService.fetchEmployeeById(id);

    }

    @PostMapping("/employee")
    public Employee createEmployee(@RequestBody Employee request) throws Exception {
        return employeeService.createEmployee(request);

    }

}
