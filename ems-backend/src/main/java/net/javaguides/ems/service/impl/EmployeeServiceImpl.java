package net.javaguides.ems.service.impl;

import net.javaguides.ems.dto.EmployeeDTO;
import net.javaguides.ems.entity.Employee;
import net.javaguides.ems.exception.ResourceNotFoundException;
import net.javaguides.ems.mapper.EmployeeMapper;
import net.javaguides.ems.repository.EmployeeRepository;
import net.javaguides.ems.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }
    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        Employee employee = EmployeeMapper.mapToEntity(employeeDTO);
        Employee savedEmp = employeeRepository.save(employee);
        return EmployeeMapper.mapToDTO(savedEmp);
    }

    @Override
    public EmployeeDTO getEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee","id",id));
        return EmployeeMapper.mapToDTO(employee);
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        List<Employee> employeeList = employeeRepository.findAll();
        return employeeList.stream().map(x->EmployeeMapper.mapToDTO(x)).collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO updateEmployee(Long id,EmployeeDTO employeeDTO) {
     employeeDTO.setId(id);
        Employee employee = EmployeeMapper.mapToEntity(employeeDTO);
        Employee foundEmployee = employeeRepository.findById(employee.getId()).orElseThrow(
                () -> new ResourceNotFoundException("Employee", "id", employeeDTO.getId())
        );
        foundEmployee.setFirstName(employeeDTO.getFirstName());
        foundEmployee.setLastName(employeeDTO.getLastName());
        foundEmployee.setEmail(employeeDTO.getEmail());
        employeeRepository.save(foundEmployee);
        return EmployeeMapper.mapToDTO(foundEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Employee", "id", id)
        );
        employeeRepository.deleteById(employee.getId());
    }
}
