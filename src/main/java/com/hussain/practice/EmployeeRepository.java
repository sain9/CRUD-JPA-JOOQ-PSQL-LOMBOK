package com.hussain.practice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
   /** where ,
           Employee is the entity name
           And Long is the datatype of the Primary key of the entity Employee

    */
}
