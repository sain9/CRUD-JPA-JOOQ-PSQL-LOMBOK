package com.hussain.practice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getEmployees(){
        return employeeRepository.findAll();
    }

    public Employee createEmployee(Employee employee) throws Exception {
        if(employee.getName() == null || employee.getName().isBlank()){
            //employee.getName() == null  means in body name field is not even provided
            //employee.getName().isBlank() means "name": "" or " " (check blank or blank space)
            throw new Exception("Name is a required field!");
        }
        employeeRepository.save(employee);
        return employee;
    }

    public Employee fetchEmployeeById(Long id) throws Exception {

            Optional<Employee> employeeOptional = employeeRepository.findById(id);

            if(employeeOptional.isPresent()){
                return employeeOptional.get();
            }

            throw new Exception("Employee Not Found");


    }

}
