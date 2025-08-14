package net.javaguides.employee_service.service.impl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import net.javaguides.employee_service.dto.APIResponseDTO;
import net.javaguides.employee_service.dto.DepartmentDTO;
import net.javaguides.employee_service.dto.EmployeeDTO;
import net.javaguides.employee_service.entity.Employee;
import net.javaguides.employee_service.exception.ResourceNotFoundException;
import net.javaguides.employee_service.mapper.EmployeeMapper;
import net.javaguides.employee_service.repository.EmployeeRepository;
import net.javaguides.employee_service.service.APIClient;
import net.javaguides.employee_service.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;
  //  private RestTemplate restTemplate;
  // private WebClient webClient;
    private APIClient apiClient;

  /*  public  EmployeeServiceImpl(EmployeeRepository employeeRepository,RestTemplate restTemplate,WebClient webClient){
        this.employeeRepository=employeeRepository;
        this.restTemplate=restTemplate;
        this.webClient=webClient;
    }

    public  EmployeeServiceImpl(EmployeeRepository employeeRepository,WebClient webClient){
        this.employeeRepository=employeeRepository;
        this.webClient=webClient;
    } */

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,APIClient apiClient){
        this.employeeRepository=employeeRepository;
        this.apiClient=apiClient;
    }

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        Employee employee = EmployeeMapper.mapToEntity(employeeDTO);
        Employee savedEmp = employeeRepository.save(employee);
        return EmployeeMapper.mapToDto(savedEmp);
    }
    @CircuitBreaker(name = "${spring.application.name}",fallbackMethod = "getDefaultDepartment")
    @Override
    public APIResponseDTO getEmployee(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Employee Not Found with id: " + id)
        );
        EmployeeDTO employeeDTO = EmployeeMapper.mapToDto(employee);

        //ResponseEntity<DepartmentDTO> responseEntity = restTemplate.getForEntity("http://localhost:8080/api/departments/code/" + employeeDTO.getDepartmentCode(), DepartmentDTO.class);
        //DepartmentDTO departmentDTO = responseEntity.getBody();

       /* DepartmentDTO departmentDTO = webClient.get()
                .uri("http://localhost:8080/api/departments/code/" + employeeDTO.getDepartmentCode())
                .retrieve()
                .bodyToMono(DepartmentDTO.class)
                .block();
        */

        DepartmentDTO departmentDTO = apiClient.getDepartmentByCode(employeeDTO.getDepartmentCode());
        APIResponseDTO apiResponseDTO = new APIResponseDTO();
        apiResponseDTO.setEmployeeDTO(employeeDTO);
        apiResponseDTO.setDepartmentDTO(departmentDTO);
        return apiResponseDTO;
    }

    public APIResponseDTO getDefaultDepartment(Long id,Exception exception) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Employee Not Found with id: " + id)
        );
        EmployeeDTO employeeDTO = EmployeeMapper.mapToDto(employee);

        DepartmentDTO defaultDepartmentDTO = new DepartmentDTO();
        defaultDepartmentDTO.setDepartmentName("R&D Department");
        defaultDepartmentDTO.setDepartmentCode("RD001");
        defaultDepartmentDTO.setDepartmentDescription("Research and Development Department");

        APIResponseDTO apiResponseDTO = new APIResponseDTO();
        apiResponseDTO.setEmployeeDTO(employeeDTO);
        apiResponseDTO.setDepartmentDTO(defaultDepartmentDTO);
        return apiResponseDTO;
    }





















    /*@Override
    public APIResponseDTO getEmployee(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Employee Not Found with id: " + id)
        );
        EmployeeDTO employeeDTO = EmployeeMapper.mapToDto(employee);

        ResponseEntity<DepartmentDTO> responseEntity = restTemplate.getForEntity("http://localhost:8080/api/departments/code/" + employeeDTO.getDepartmentCode(), DepartmentDTO.class);

        DepartmentDTO departmentDTO = responseEntity.getBody();

       // APIResponseDTO apiResponseDTO = new APIResponseDTO(employeeDTO,departmentDTO);
        APIResponseDTO apiResponseDTO = new APIResponseDTO();

           apiResponseDTO.setEmployeeDTO(employeeDTO);
         apiResponseDTO.setDepartmentDTO(departmentDTO);

        return apiResponseDTO;
    }*/


}
