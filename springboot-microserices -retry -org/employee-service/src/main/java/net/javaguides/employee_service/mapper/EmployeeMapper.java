package net.javaguides.employee_service.mapper;

import net.javaguides.employee_service.dto.EmployeeDTO;
import net.javaguides.employee_service.entity.Employee;

public class EmployeeMapper {

    public  static EmployeeDTO mapToDto(Employee employee){
        EmployeeDTO employeeDTO = new EmployeeDTO(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getDepartmentCode(),
                employee.getOrganisationCode()
        );
        return employeeDTO;
    }

    public  static  Employee mapToEntity(EmployeeDTO employeeDTO){
        Employee employee = new Employee(
                employeeDTO.getId(),
                employeeDTO.getFirstName(),
                employeeDTO.getLastName(),
                employeeDTO.getEmail(),
                employeeDTO.getDepartmentCode(),
                employeeDTO.getOrganisationCode()
        );
        return employee;
    }
}
