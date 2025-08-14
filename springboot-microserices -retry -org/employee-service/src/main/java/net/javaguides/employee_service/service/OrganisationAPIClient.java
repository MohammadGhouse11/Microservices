package net.javaguides.employee_service.service;

import net.javaguides.employee_service.dto.OrganisationDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "organisation-service-app",
        url = "http://localhost:8083/"
)
public interface OrganisationAPIClient {
    @GetMapping(value = "/api/organisation/{code}")
    OrganisationDTO getOrganisationByCode(@PathVariable("code") String organisationCode);
}
