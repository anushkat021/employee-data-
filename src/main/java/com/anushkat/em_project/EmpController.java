package com.anushkat.em_project;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
public class EmpController {
  
  // List<Employee> employees= new ArrayList<>();
  // EmpService employeeService= new EmpServiceImpl();

  //dependency injection
  @Autowired
  EmpService employeeService;

  @GetMapping("employees")
  public List<Employee> getAllEmployee(){
    // Employee emp= new Employee();
    // emp.setName("Anushka");
    // employees.add(emp);
    // employees.add(null);
    return employeeService.readEmployees();
  }

  @PostMapping("employees")
  public String createEmployee(@RequestBody Employee employee){
    // employees.add(employee);
    return employeeService.createEmployee(employee);
  }

  @DeleteMapping("employees/{id}")
  public String deleteEmployee(@PathVariable Integer id){
    if(employeeService.deleteEmployee(id)){
      return "Deleted Successfully";
    }
    return "Not Found";

  }

  @PutMapping("employees/{id}")
  public String updateEmployee(@PathVariable Integer id, @RequestBody Employee newEmployee) {
      return employeeService.updateEmployee(id,newEmployee);
  }
}
