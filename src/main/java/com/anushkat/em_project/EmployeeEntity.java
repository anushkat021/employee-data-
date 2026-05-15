package com.anushkat.em_project;
//to communicate with the database

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="emp_table")
public class EmployeeEntity {

  @Id  //primary key
  @GeneratedValue(strategy= GenerationType.AUTO)
  private Integer id;
  private String name;
  private String phone;
  private String email;
}
