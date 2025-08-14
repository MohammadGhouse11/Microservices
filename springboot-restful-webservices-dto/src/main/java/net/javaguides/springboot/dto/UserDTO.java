package net.javaguides.springboot.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Schema(name = "USER", description = "UserDTO Model Information")
public class UserDTO {

    @Schema(name = "User Id", description = "User Id")
    private Long id;
    @Schema(name ="User Surname" , description = "User First Name")
    @NotBlank(message = "FirstName cannot be blank")
    @Size(min = 2, max = 50)
    private String firstName;
    @Schema(name = "User Last Name", description = "User Last Name")
    @NotEmpty(message = "LastName cannot be empty")
    private String lastName;
    @Schema(name = "User Email Address", description = "User Email")
    @NotEmpty(message = "Email cannot be empty")
    @Email(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z]+\\.com$", message = "Email must be from example.com domain")
    private String email;

    public UserDTO() {
    }

    public UserDTO(Long id, String firstName, String lastName, String email) {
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

