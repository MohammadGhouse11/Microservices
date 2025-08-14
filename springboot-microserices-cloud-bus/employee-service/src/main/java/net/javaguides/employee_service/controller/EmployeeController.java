package net.javaguides.employee_service.controller;

import net.javaguides.employee_service.dto.APIResponseDTO;
import net.javaguides.employee_service.dto.EmployeeDTO;
import net.javaguides.employee_service.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO employeeDTO){
        EmployeeDTO employee = employeeService.createEmployee(employeeDTO);
        return  new ResponseEntity<>(employee, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public  ResponseEntity<APIResponseDTO> getEmployee(@PathVariable Long id){
        APIResponseDTO employee = employeeService.getEmployee(id);
        return  new ResponseEntity<>(employee,HttpStatus.OK);
    }
}
