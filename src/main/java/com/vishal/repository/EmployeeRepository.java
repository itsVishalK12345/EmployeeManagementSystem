package com.vishal.repository;

import com.vishal.dto.EmployeeResDTO;
import com.vishal.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee,Long>{
      public Optional<Employee> findByEmail(String email);

}
