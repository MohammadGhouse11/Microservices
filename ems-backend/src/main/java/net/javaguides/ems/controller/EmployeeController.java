package net.javaguides.ems.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import net.javaguides.ems.dto.EmployeeDTO;
import net.javaguides.ems.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/employees")
@Tag(name = "EMS CRUD REST APIS",
    description = "CREATE, READ, READ ALL, UPDATE AND DELETE EMPLOYEE")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }
    @Operation(summary = "Create Employee REST API",
    description = "Save Employee to the database")
    @ApiResponse(responseCode = "201",
    description = "HTTP Status Code 201 CREATED")
    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO employeeDTO){
        EmployeeDTO employee = employeeService.createEmployee(employeeDTO);
        return new ResponseEntity<>(employee, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Read Employee REST API",
            description = "Read Employee From Database"
    )
    @ApiResponse(
             responseCode = "200",
            description = "HTTP Status Code 200 OK"
    )
    @GetMapping(value = "/{id}")
    public ResponseEntity<EmployeeDTO> getEmployee(@PathVariable Long id){
        EmployeeDTO employee = employeeService.getEmployee(id);
        return ResponseEntity.ok(employee);
    }

    @Operation(
            summary = "Read All Employees REST API",
            description = "Read All Employees from Database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status Code 200 ok"
    )
    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(){
        List<EmployeeDTO> allEmployees = employeeService.getAllEmployees();
        return ResponseEntity.ok(allEmployees);
    }

    @Operation(
            summary = "Upadte Employee REST API",
            description = "Update Existing Employee in Database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 Ok"
    )
    @PutMapping(value = "/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable Long id,@RequestBody EmployeeDTO employeeDTO){
        EmployeeDTO updateEmployee = employeeService.updateEmployee(id, employeeDTO);
        return ResponseEntity.ok(updateEmployee);
    }

    @Operation(
            summary = "Delete Employee REST API",
            description = "Delete Existing Employee from Database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 OK"
    )
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee Deleted whose id : "+id);
    }
}
