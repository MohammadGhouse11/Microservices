package net.javaguides.department_service.service;

import net.javaguides.department_service.dto.DepartmentDTO;

import java.util.List;
import java.util.Optional;

public interface DepartmentService {
    DepartmentDTO saveDepartment(DepartmentDTO departmentDTO);

    DepartmentDTO getDepartment(Long id);

    List<DepartmentDTO> getAllDepartments();

    DepartmentDTO getDepartmentByCode(String departmentCode);
}
