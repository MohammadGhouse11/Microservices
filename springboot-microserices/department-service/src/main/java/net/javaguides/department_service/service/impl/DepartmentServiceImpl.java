package net.javaguides.department_service.service.impl;

import net.javaguides.department_service.dto.DepartmentDTO;
import net.javaguides.department_service.entity.Department;
import net.javaguides.department_service.exception.ResourceNotFoundException;
import net.javaguides.department_service.mapper.DepartmentMapper;
import net.javaguides.department_service.repository.DepartmentRepository;
import net.javaguides.department_service.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository){
        this.departmentRepository=departmentRepository;
    }

    @Override
    public DepartmentDTO saveDepartment(DepartmentDTO departmentDTO) {
        Department department = DepartmentMapper.mapToEntity(departmentDTO);
        Department savedDept = departmentRepository.save(department);
       return DepartmentMapper.mapToDto(savedDept);
    }

    @Override
    public DepartmentDTO getDepartment(Long id) {
        Department department = departmentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Department Not Found with id: " + id));
        return DepartmentMapper.mapToDto(department);
    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {
        List<Department> all = departmentRepository.findAll();
        return all.stream().map(DepartmentMapper::mapToDto).toList();
    }

    @Override
    public DepartmentDTO getDepartmentByCode(String departmentCode) {
        Department department = departmentRepository.findByDepartmentCode(departmentCode).orElseThrow(
                () -> new ResourceNotFoundException("Department Not Found with code: " + departmentCode)
        );
        return DepartmentMapper.mapToDto(department);
    }


}
