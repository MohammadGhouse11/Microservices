package net.javaguides.employee_service.service.impl;

import io.github.resilience4j.retry.annotation.Retry;
import net.javaguides.employee_service.dto.APIResponseDTO;
import net.javaguides.employee_service.dto.DepartmentDTO;
import net.javaguides.employee_service.dto.EmployeeDTO;
import net.javaguides.employee_service.dto.OrganisationDTO;
import net.javaguides.employee_service.entity.Employee;
import net.javaguides.employee_service.exception.ResourceNotFoundException;
import net.javaguides.employee_service.mapper.EmployeeMapper;
import net.javaguides.employee_service.repository.EmployeeRepository;
import net.javaguides.employee_service.service.DepartmentAPIClient;
import net.javaguides.employee_service.service.EmployeeService;
import net.javaguides.employee_service.service.OrganisationAPIClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Value("${spring.application.name}")
    private String applicationName;

    private final EmployeeRepository employeeRepository;
    private final DepartmentAPIClient departmentAPIClient;
    private final OrganisationAPIClient organisationAPIClient;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentAPIClient departmentAPIClient, OrganisationAPIClient organisationAPIClient) {
        this.employeeRepository = employeeRepository;
        this.departmentAPIClient = departmentAPIClient;
        this.organisationAPIClient = organisationAPIClient;
    }

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        Employee employee = EmployeeMapper.mapToEntity(employeeDTO);
        Employee savedEmp = employeeRepository.save(employee);
        return EmployeeMapper.mapToDto(savedEmp);
    }

    @Override
    public APIResponseDTO getEmployee(Long id) {
        System.out.println("Inside getEmployeeById() Method");

        // Fetch Employee by ID
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Employee Not Found with id: " + id)
        );
        EmployeeDTO employeeDTO = EmployeeMapper.mapToDto(employee);

        // Fetch Department and Organisation details with separate fallback mechanisms
        DepartmentDTO departmentDTO = getDepartmentWithFallback(employeeDTO.getDepartmentCode());
        OrganisationDTO organisationDTO = getOrganisationWithFallback(employeeDTO.getOrganisationCode());

        // Prepare API Response
        APIResponseDTO apiResponseDTO = new APIResponseDTO();
        apiResponseDTO.setEmployeeDTO(employeeDTO);
        apiResponseDTO.setDepartmentDTO(departmentDTO);
        apiResponseDTO.setOrganisationDTO(organisationDTO);
        return apiResponseDTO;
    }

    // Method to fetch Department with fallback
    @Retry(name = "department-service-app", fallbackMethod = "departmentFallback")
    public DepartmentDTO getDepartmentWithFallback(String departmentCode) {
        return departmentAPIClient.getDepartmentByCode(departmentCode);
    }

    // Method to fetch Organisation with fallback
    @Retry(name = "organisation-service-app", fallbackMethod = "organisationFallback")
    public OrganisationDTO getOrganisationWithFallback(String organisationCode) {
        return organisationAPIClient.getOrganisationByCode(organisationCode);
    }

    // Fallback for Department service
    public DepartmentDTO departmentFallback(String departmentCode, Throwable throwable) {
        System.out.println("Fallback for Department triggered: " + throwable.getMessage());
        DepartmentDTO defaultDepartment = new DepartmentDTO();
        defaultDepartment.setDepartmentCode("Default-Dept");
        defaultDepartment.setDepartmentName("Default Department");
        defaultDepartment.setDepartmentDescription("This is a fallback department.");
        return defaultDepartment;
    }

    // Fallback for Organisation service
    public OrganisationDTO organisationFallback(String organisationCode, Throwable throwable) {
        System.out.println("Fallback for Organisation triggered: " + throwable.getMessage());
        OrganisationDTO defaultOrganisation = new OrganisationDTO();
        defaultOrganisation.setOrganisationCode("Default-Org");
        defaultOrganisation.setOrganisationName("Default Organisation");
        defaultOrganisation.setOrganisationDescription("This is a fallback organisation.");
        return defaultOrganisation;
    }
}
