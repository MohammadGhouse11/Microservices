package net.javaguides.department_service.mapper;

import net.javaguides.department_service.dto.DepartmentDTO;
import net.javaguides.department_service.entity.Department;

public class DepartmentMapper {

    public static DepartmentDTO mapToDto(Department department){
        DepartmentDTO departmentDTO = new DepartmentDTO(
                department.getId(),
                department.getDepartmentName(),
                department.getDepartmentDescription(),
                department.getDepartmentCode()
        );
        return departmentDTO;
    }

    public  static  Department mapToEntity(DepartmentDTO departmentDTO){
        Department department = new Department(
                departmentDTO.getId(),
                departmentDTO.getDepartmentName(),
                departmentDTO.getDepartmentDescription(),
                departmentDTO.getDepartmentCode()
        );
        return department;
    }
}
