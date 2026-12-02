package com.rabtech.employee.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="employees")
public class Employee {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String name;
    @Email @NotBlank private String email;
    @PositiveOrZero private double salary;
    public Employee() {}
    public Long getId(){return id;} public String getName(){return name;}
    public String getEmail(){return email;} public double getSalary(){return salary;}
    public void setName(String name){this.name=name;} public void setEmail(String email){this.email=email;}
    public void setSalary(double salary){this.salary=salary;}
}
