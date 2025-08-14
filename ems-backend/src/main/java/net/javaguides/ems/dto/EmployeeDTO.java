package net.javaguides.ems.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "EMPLOYEE",description = "Employee Model Information")
public class EmployeeDTO {
    @Schema(name = "Employee Id",
    description = "Employee Id")
    private Long id;
    @Schema(name = "Employee Surname",
    description = "Employee First Name")
    private String firstName;
    @Schema(name = "Employee Last Name",
    description = "Employee Last Name")
    private String lastName;
    @Schema(name = "Employee Email",
    description = "Employee Email")
    private String email;

    public EmployeeDTO() {
    }

    public EmployeeDTO(Long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
