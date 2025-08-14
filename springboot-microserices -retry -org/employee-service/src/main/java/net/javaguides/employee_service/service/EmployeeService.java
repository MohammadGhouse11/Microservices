package net.javaguides.employee_service.service;

import net.javaguides.employee_service.dto.APIResponseDTO;
import net.javaguides.employee_service.dto.EmployeeDTO;

public interface EmployeeService {

    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

    APIResponseDTO getEmployee(Long id);
}
