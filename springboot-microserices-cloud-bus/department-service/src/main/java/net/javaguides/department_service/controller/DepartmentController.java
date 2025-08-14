package net.javaguides.department_service.controller;

import net.javaguides.department_service.dto.DepartmentDTO;
import net.javaguides.department_service.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/departments")
public class DepartmentController {

    private DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService){
        this.departmentService=departmentService;
    }

    @PostMapping
    public ResponseEntity<DepartmentDTO> saveDepartment(@RequestBody DepartmentDTO departmentDTO){
        DepartmentDTO dto = departmentService.saveDepartment(departmentDTO);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @GetMapping(value = "/{id}")
    public  ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable Long id){
        DepartmentDTO department = departmentService.getDepartment(id);
        return  new ResponseEntity<>(department,HttpStatus.OK);
    }

    @GetMapping(value = "/code/{code}")
    public  ResponseEntity<DepartmentDTO> getDepartmentByCode(@PathVariable("code") String departmentCode){
        DepartmentDTO code = departmentService.getDepartmentByCode(departmentCode);
        return  new ResponseEntity<>(code,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<DepartmentDTO>> getAllDepartments(){
        List<DepartmentDTO> list = departmentService.getAllDepartments();
        return  new ResponseEntity<>(list,HttpStatus.OK);
    }
}
