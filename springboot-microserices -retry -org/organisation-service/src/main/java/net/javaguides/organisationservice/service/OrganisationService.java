package net.javaguides.organisationservice.service;

import net.javaguides.organisationservice.dto.OrganisationDTO;

public interface OrganisationService {
    OrganisationDTO createOrganisation(OrganisationDTO organisationDTO);
    OrganisationDTO getOrganisationByCode(String code);
}
