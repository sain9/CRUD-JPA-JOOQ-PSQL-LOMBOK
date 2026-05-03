package com.hussain.practice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getEmployees(){
        return employeeRepository.findAll();
    }

//    public void createEmployee(List<Employee> employees) throws Exception {
//
//        for(int i = 0; i < employees.size(); i++){
//            if(i == employees.size()-1 ){
//                int x = 100/0;
//            }
//            employeeRepository.save(employees.get(i));
//        }
//    }

    @Transactional
    public void createEmployee(List<Employee> employees) throws Exception {

        for(int i = 0; i < employees.size(); i++){
            if(i == employees.size()-1 ){
                int x = 100/0;
            }
            employeeRepository.save(employees.get(i));
        }
    }

    public Employee fetchEmployeeById(Long id) throws Exception {

            Optional<Employee> employeeOptional = employeeRepository.findById(id);

            if(employeeOptional.isPresent()){
                return employeeOptional.get();
            }

            throw new Exception("Employee Not Found");


    }

}
