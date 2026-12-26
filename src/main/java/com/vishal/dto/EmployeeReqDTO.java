package com.vishal.dto;

import jakarta.validation.constraints.*;

public class EmployeeReqDTO {
    @NotBlank(message="First name is Required.")
    private String  firstName;

    @NotBlank(message = "Last  Name is Required.")
    private String lastName;

    @NotBlank(message = "Email is Required field.")
    @Email(message = "Enter the valid Email Address.")
    private String email;

    @NotBlank(message = "Deparment is Requird." )
    private String department;

    @NotNull(message = "Salary Should not be null.")
    @Positive(message = "")
    @Max(value = 30000, message = "salary should be Grater Than 15000")
    @Min(value = 15000, message = "Salary less than 30000 ")
    private Double salary;

    @NotBlank
    private String designation;

    public EmployeeReqDTO(String department, String designation, String email, String firstName, String lastName, Double salary) {
        this.department = department;
        this.designation = designation;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    public EmployeeReqDTO() {
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
