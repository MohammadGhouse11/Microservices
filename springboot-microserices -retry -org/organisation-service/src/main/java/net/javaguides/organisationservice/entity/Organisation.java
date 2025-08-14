package net.javaguides.organisationservice.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
@Entity
@Table(name = "organisation_tbl")
public class Organisation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String organisationName;
    @Column(nullable = false)
    private String organisationDescription;
    @Column(nullable = false,unique = true)
    private String organisationCode;
    @CreationTimestamp
    private LocalDateTime createdDate;

    public Organisation() {
    }

    public Organisation(Long id, String organisationName, String organisationDescription, String organisationCode, LocalDateTime createdDate) {
        this.id = id;
        this.organisationName = organisationName;
        this.organisationDescription = organisationDescription;
        this.organisationCode = organisationCode;
        this.createdDate = createdDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrganisationName() {
        return organisationName;
    }

    public void setOrganisationName(String organisationName) {
        this.organisationName = organisationName;
    }

    public String getOrganisationDescription() {
        return organisationDescription;
    }

    public void setOrganisationDescription(String organisationDescription) {
        this.organisationDescription = organisationDescription;
    }

    public String getOrganisationCode() {
        return organisationCode;
    }

    public void setOrganisationCode(String organisationCode) {
        this.organisationCode = organisationCode;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}
