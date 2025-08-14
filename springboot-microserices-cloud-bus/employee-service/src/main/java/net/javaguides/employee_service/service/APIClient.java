package net.javaguides.employee_service.service;

import net.javaguides.employee_service.dto.DepartmentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url="http://localhost:8080",value="department-service")
@FeignClient(name = "department-service-app")
public interface APIClient {
    @GetMapping(value = "/api/departments/code/{code}")
    DepartmentDTO getDepartmentByCode(@PathVariable("code") String departmentCode);
}
