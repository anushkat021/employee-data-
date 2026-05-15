package com.anushkat.em_project;
import java.util.List;

public interface  EmpService {
  String createEmployee(Employee employee);
  List<Employee> readEmployees();
  boolean deleteEmployee(Integer id);
  String updateEmployee(Integer id,Employee newEmployee);
}
