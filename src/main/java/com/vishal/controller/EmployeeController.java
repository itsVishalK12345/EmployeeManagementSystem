package com.vishal.controller;

import com.vishal.dto.EmployeeReqDTO;
import com.vishal.dto.EmployeeResDTO;
import java.util.List;
import com.vishal.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> registerEmployee(@Valid @RequestBody EmployeeReqDTO empReq){
      return  ResponseEntity.status(HttpStatus.CREATED).body(service.registerEmployee(empReq));

    }
    @GetMapping
    public List<EmployeeResDTO> getAllEmp(){
        return service.getAllEmp();
    }

    @GetMapping("/email/{email}")
    public EmployeeResDTO getByEmail(@PathVariable String email){
       return service.findByEmail(email);
    }
    @GetMapping("/id/{id}")
    public EmployeeResDTO getById(@PathVariable Long id){
       return service.findById(id);
    }
    @DeleteMapping("/email/{email}")
    public String deleteByEmail(@PathVariable String email){
        return service.deleteEmployee(email);
    }
    @DeleteMapping("/id/{id}")
    public String deleteById(@PathVariable Long id){
        return service.deleteById(id);
    }

     @PatchMapping("/update/id/{id}")
    public EmployeeResDTO updateEmployee( @PathVariable Long id, @RequestBody EmployeeReqDTO req){
       return service.patchEmployee(id,req);
     }

}
