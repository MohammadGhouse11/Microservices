package net.javaguides.employee_service.service.impl;

import feign.FeignException;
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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

@Service
public class EmployeeServiceImpl1 implements EmployeeService {

    @Value("${spring.application.name}")
    private String applicationName;

    private EmployeeRepository employeeRepository;
    private DepartmentAPIClient departmentAPIClient;
    private OrganisationAPIClient organisationAPIClient;

    public EmployeeServiceImpl1(EmployeeRepository employeeRepository, DepartmentAPIClient apiClient, OrganisationAPIClient organisationAPIClient) {
        this.employeeRepository = employeeRepository;
        this.departmentAPIClient = apiClient;
        this.organisationAPIClient = organisationAPIClient;
    }

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        Employee employee = EmployeeMapper.mapToEntity(employeeDTO);
        Employee savedEmp = employeeRepository.save(employee);
        return EmployeeMapper.mapToDto(savedEmp);
    }

    @Override
    //@Retry(name = "${spring.application.name}", fallbackMethod = "getDefaultApiResponse")
    public APIResponseDTO getEmployee(Long id) {
        System.out.println("Inside getEmployeeById() Method");
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Employee Not Found with id: " + id)
        );
        EmployeeDTO employeeDTO = EmployeeMapper.mapToDto(employee);

        // Fetch department and organisation with retry and fallback
        DepartmentDTO departmentDTO = fetchDepartmentWithFaultTolerance(employeeDTO.getDepartmentCode());
        OrganisationDTO organisationDTO = fetchOrganisationWithFaultTolerance(employeeDTO.getOrganisationCode());

        // Prepare the response
        APIResponseDTO apiResponseDTO = new APIResponseDTO();
        apiResponseDTO.setEmployeeDTO(employeeDTO);

        // Check which service failed and provide appropriate fallback data
        if (departmentDTO == null) {
            System.out.println("Department service is down, using default department.");
            apiResponseDTO.setDepartmentDTO(getDefaultDepartment(employeeDTO.getDepartmentCode()));
        } else {
            apiResponseDTO.setDepartmentDTO(departmentDTO);
        }

        if (organisationDTO == null) {
            System.out.println("Organisation service is down, using default organisation.");
            apiResponseDTO.setOrganisationDTO(getDefaultOrganisation(employeeDTO.getOrganisationCode()));
        } else {
            apiResponseDTO.setOrganisationDTO(organisationDTO);
        }

        return apiResponseDTO;
    }

    // Fetch department with fault tolerance
    @Retry(name = "department-service-app", fallbackMethod = "getFallbackDepartment")
    public DepartmentDTO fetchDepartmentWithFaultTolerance(String departmentCode) {
        System.out.println("Fetching department with code: " + departmentCode);
        try {
            return departmentAPIClient.getDepartmentByCode(departmentCode);
        } catch (FeignException | RestClientException ex) {
            System.out.println("Error while calling department service: " + ex.getMessage());
            return null; // Returning null to indicate service failure
        }
    }

    // Fetch organisation with fault tolerance
    @Retry(name = "organisation-service-app", fallbackMethod = "getFallbackOrganisation")
    public OrganisationDTO fetchOrganisationWithFaultTolerance(String organisationCode) {
        System.out.println("Fetching organisation with code: " + organisationCode);
        try {
            return organisationAPIClient.getOrganisationByCode(organisationCode);
        } catch (FeignException | RestClientException ex) {
            System.out.println("Error while calling organisation service: " + ex.getMessage());
            return null; // Returning null to indicate service failure
        }
    }

    // Fallback method for department service
    public DepartmentDTO getFallbackDepartment(String departmentCode, Throwable exception) {
        System.out.println("Fallback for Department Service. Department Code: " + departmentCode + ". Reason: " + exception.getMessage());
        DepartmentDTO defaultDepartmentDTO = new DepartmentDTO();
        defaultDepartmentDTO.setDepartmentName("Default Department");
        defaultDepartmentDTO.setDepartmentCode("DEF001");
        defaultDepartmentDTO.setDepartmentDescription("This is the default department.");
        return defaultDepartmentDTO;
    }

    // Fallback method for organisation service
    public OrganisationDTO getFallbackOrganisation(String organisationCode, Throwable exception) {
        System.out.println("Fallback for Organisation Service. Organisation Code: " + organisationCode + ". Reason: " + exception.getMessage());
        OrganisationDTO defaultOrganisationDTO = new OrganisationDTO();
        defaultOrganisationDTO.setOrganisationName("Default Organisation");
        defaultOrganisationDTO.setOrganisationCode("DEF001");
        defaultOrganisationDTO.setOrganisationDescription("This is the default organisation.");
        return defaultOrganisationDTO;
    }

    // Default department when service is unavailable
    public DepartmentDTO getDefaultDepartment(String departmentCode) {
        System.out.println("Using default department as fallback. Department Code: " + departmentCode);
        DepartmentDTO defaultDepartmentDTO = new DepartmentDTO();
        defaultDepartmentDTO.setDepartmentName("Default Department");
        defaultDepartmentDTO.setDepartmentCode("DEF001");
        defaultDepartmentDTO.setDepartmentDescription("This is the default department.");
        return defaultDepartmentDTO;
    }

    // Default organisation when service is unavailable
    public OrganisationDTO getDefaultOrganisation(String organisationCode) {
        System.out.println("Using default organisation as fallback. Organisation Code: " + organisationCode);
        OrganisationDTO defaultOrganisationDTO = new OrganisationDTO();
        defaultOrganisationDTO.setOrganisationName("Default Organisation");
        defaultOrganisationDTO.setOrganisationCode("DEF001");
        defaultOrganisationDTO.setOrganisationDescription("This is the default organisation.");
        return defaultOrganisationDTO;
    }

    // Default API response when any service fails
    public APIResponseDTO getDefaultApiResponse(Long id, Throwable exception) {
        System.out.println("Fallback for Employee Service. Reason: " + exception.getMessage());

        // Fallback response with default department and organisation
        APIResponseDTO defaultApiResponseDTO = new APIResponseDTO();
        EmployeeDTO defaultEmployeeDTO = new EmployeeDTO();
        defaultEmployeeDTO.setId(id);
        defaultEmployeeDTO.setFirstName("Default");
        defaultEmployeeDTO.setLastName("Employee");
        defaultEmployeeDTO.setEmail("default@example.com");

        defaultApiResponseDTO.setEmployeeDTO(defaultEmployeeDTO);
        defaultApiResponseDTO.setDepartmentDTO(getDefaultDepartment("DEF001"));
        defaultApiResponseDTO.setOrganisationDTO(getDefaultOrganisation("DEF001"));

        return defaultApiResponseDTO;
    }
}
