package net.javaguides.ems.service;

import net.javaguides.ems.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

    EmployeeDTO getEmployee(Long id);

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO updateEmployee(Long id,EmployeeDTO employeeDTO);

    void deleteEmployee(Long id);
}
