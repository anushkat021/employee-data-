package com.anushkat.em_project;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EmpServiceImpl implements EmpService{

  @Autowired
  private EmployeeRespository employeeRespository;
  // List<Employee> employees= new ArrayList<>();

  @Override
  public String createEmployee(Employee employee) {
   
    // employees.add(employee);
    EmployeeEntity employeeEntity= new EmployeeEntity();
     //employee to entity conversion
    BeanUtils.copyProperties(employee, employeeEntity);
    employeeRespository.save(employeeEntity);
    return "Saved Successfully";
  }

  @Override
  public List<Employee> readEmployees() {
    List<EmployeeEntity> employeeList= employeeRespository.findAll();
    List<Employee> employees= new ArrayList<>();

    for(EmployeeEntity emp: employeeList){
      Employee employee= new Employee();
      //entity to employee conversion
      BeanUtils.copyProperties(emp, employee);
      employees.add(employee);
    }
    return employees;
  }

  @Override
  public boolean deleteEmployee(Integer id) {
  //  employees.remove(id);
  EmployeeEntity emp=employeeRespository.findById(id).get();
  employeeRespository.delete(emp);
   return true;
  }

  @Override
  public String updateEmployee(Integer id, Employee newEmployee){
    EmployeeEntity emp= employeeRespository.findById(id).get();
    BeanUtils.copyProperties(newEmployee, emp, "id"); //copies everything except the id
    employeeRespository.save(emp);
    return "updated successfully";
  }
  
}
