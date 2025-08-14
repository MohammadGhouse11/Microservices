package net.javaguides.organisationservice.mapper;

import net.javaguides.organisationservice.dto.OrganisationDTO;
import net.javaguides.organisationservice.entity.Organisation;

public class OrganisationMapper {
    public static Organisation mapToEntity(OrganisationDTO organisationDTO){
        Organisation organisation = new Organisation(
                organisationDTO.getId(),
                organisationDTO.getOrganisationName(),
                organisationDTO.getOrganisationDescription(),
                organisationDTO.getOrganisationCode(),
                organisationDTO.getCreatedDate()
        );
        return organisation;
    }

    public static OrganisationDTO mapToDto(Organisation organisation){
        OrganisationDTO organisationDTO = new OrganisationDTO(
                organisation.getId(),
                organisation.getOrganisationName(),
                organisation.getOrganisationDescription(),
                organisation.getOrganisationCode(),
                organisation.getCreatedDate()
        );
        return organisationDTO;
    }
}
