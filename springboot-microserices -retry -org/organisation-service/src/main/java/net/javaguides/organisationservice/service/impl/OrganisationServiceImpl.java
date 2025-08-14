package net.javaguides.organisationservice.service.impl;

import net.javaguides.organisationservice.dto.OrganisationDTO;
import net.javaguides.organisationservice.entity.Organisation;
import net.javaguides.organisationservice.mapper.OrganisationMapper;
import net.javaguides.organisationservice.repository.OrganisationRepository;
import net.javaguides.organisationservice.service.OrganisationService;
import org.springframework.stereotype.Service;

@Service
public class OrganisationServiceImpl implements OrganisationService {

    private OrganisationRepository organisationRepository;

    public OrganisationServiceImpl(OrganisationRepository organisationRepository){
        this.organisationRepository=organisationRepository;
    }


    @Override
    public OrganisationDTO createOrganisation(OrganisationDTO organisationDTO) {
        Organisation organisation = OrganisationMapper.mapToEntity(organisationDTO);
        Organisation savedOrganisation = organisationRepository.save(organisation);
        return OrganisationMapper.mapToDto(savedOrganisation);
    }

    @Override
    public OrganisationDTO getOrganisationByCode(String code) {
        Organisation organisation = organisationRepository.findByorganisationCode(code).orElseThrow(
                () -> new RuntimeException("Organisation with code Not Found: " + code));
        return OrganisationMapper.mapToDto(organisation);
    }


}
