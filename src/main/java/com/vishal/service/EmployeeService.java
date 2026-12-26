package com.vishal.service;

import java.util.List;
import com.vishal.dto.EmployeeReqDTO;
import com.vishal.dto.EmployeeResDTO;
import com.vishal.entity.Employee;
import com.vishal.exception.EmployeeNotFoundException;
import com.vishal.repository.EmployeeRepository;
import jakarta.validation.constraints.Email;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;
import com.vishal.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public String  registerEmployee(EmployeeReqDTO dto){
          Employee employee=new Employee();
          employee.setDepartment(dto.getDepartment());
          employee.setDesignation(dto.getDesignation());
          employee.setEmail(dto.getEmail());
          employee.setFirstName(dto.getFirstName());
          employee.setLastName(dto.getLastName());
          employee.setSalary(dto.getSalary());

        repository.save(employee);
        return "Employee Save Successfully.";
    }
    public List<EmployeeResDTO> getAllEmp() {

        return repository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    private EmployeeResDTO convertToDTO(Employee employee) {

        EmployeeResDTO dto = new EmployeeResDTO();

        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setDepartment(employee.getDepartment());
        dto.setSalary(employee.getSalary());
        dto.setDesignation(employee.getDesignation());

        return dto;
    }

    private static Employee convertToEmployee(EmployeeReqDTO dto){
        Employee employee=new Employee();
          employee.setSalary(dto.getSalary());
          employee.setLastName(dto.getLastName());
          employee.setEmail(dto.getEmail());
          employee.setDepartment(dto.getDepartment());
          employee.setDesignation(dto.getDesignation());
          employee.setFirstName(dto.getFirstName());
         return employee;
    }

    public EmployeeResDTO findByEmail(String email){
       Employee emp=repository.findByEmail(email).orElseThrow(()->new EmployeeNotFoundException(email+" is not Found."));
       return convertToDTO(emp);
    }
    public EmployeeResDTO findById(Long id){
        Employee emp= repository.findById(id).orElseThrow(()-> new EmployeeNotFoundException(id+" is not Found"));
        return convertToDTO(emp);
    }

    public String deleteEmployee(String email){
        Employee emp=repository.findByEmail(email).orElseThrow(()->new EmployeeNotFoundException(email +" is not found!"));
        repository.delete(emp);
        return email+" Employee deleted successfully ";
    }


    public String deleteById(Long id){
        Employee emp =repository.findById(id).orElseThrow(()->new EmployeeNotFoundException(id+" is not available."));
        repository.delete(emp);
        return "Employee Deleted Successfully";
    }

    public EmployeeResDTO patchEmployee(Long id, EmployeeReqDTO dto) {

        Employee employee = repository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found: " + id));
        if (dto.getFirstName() != null) {
            employee.setFirstName(dto.getFirstName());
        }
        if (dto.getLastName() != null) {
            employee.setLastName(dto.getLastName());
        }
        if (dto.getEmail() != null) {
            employee.setEmail(dto.getEmail());
        }
        if (dto.getDepartment() != null) {
            employee.setDepartment(dto.getDepartment());
        }
        if (dto.getSalary() != null) {
            employee.setSalary(dto.getSalary());
        }
        if (dto.getDesignation() != null) {
            employee.setDesignation(dto.getDesignation());
        }
        Employee updated = repository.save(employee);
        return convertToDTO(updated);
    }
}
