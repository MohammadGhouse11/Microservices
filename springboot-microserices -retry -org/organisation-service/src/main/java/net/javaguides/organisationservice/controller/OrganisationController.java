package net.javaguides.organisationservice.controller;

import net.javaguides.organisationservice.dto.OrganisationDTO;
import net.javaguides.organisationservice.service.OrganisationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/organisation")
public class OrganisationController {

    private OrganisationService organisationService;

    public OrganisationController(OrganisationService organisationService){
        this.organisationService=organisationService;
    }

    @PostMapping
    public ResponseEntity<OrganisationDTO> createOrganisation(@RequestBody OrganisationDTO organisationDTO){
        OrganisationDTO organisation = organisationService.createOrganisation(organisationDTO);
        return new ResponseEntity<>(organisation, HttpStatus.CREATED);
    }
    @GetMapping(value = "/{code}")
    public ResponseEntity<OrganisationDTO> getOrganisationByCode(@PathVariable("code") String code){
        OrganisationDTO organisationByCode = organisationService.getOrganisationByCode(code);
        return ResponseEntity.ok(organisationByCode);
    }


}
