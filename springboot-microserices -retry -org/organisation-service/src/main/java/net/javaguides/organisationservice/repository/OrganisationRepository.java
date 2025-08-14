package net.javaguides.organisationservice.repository;
import net.javaguides.organisationservice.entity.Organisation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrganisationRepository extends JpaRepository<Organisation,Long> {
Optional<Organisation> findByorganisationCode(String code);

}
