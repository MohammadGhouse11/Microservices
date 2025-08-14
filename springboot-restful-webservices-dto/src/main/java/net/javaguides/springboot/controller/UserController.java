package net.javaguides.springboot.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import net.javaguides.springboot.dto.UserDTO;
import net.javaguides.springboot.entity.User;
import net.javaguides.springboot.exception.ErrorDetails;
import net.javaguides.springboot.exception.ResourceNotFoundException;
import net.javaguides.springboot.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping(value = "/api/users")
@Tag(name = "CRUD REST APIs User Resource",
    description = "Create User, Get User, Get All Users,Update User, Delete User")
public class UserController {

    private UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }
    @Operation(summary = "Create User REST API",
                description = "Save User in a Database")
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status 201 CREATED"
    )
    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody @Valid UserDTO userDTO){
        UserDTO savedUser = userService.createUser(userDTO);
        return  new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Get User REST API",
            description = "Read User From Database"
    )
    @ApiResponse(responseCode = "200",
            description = "HTTP Status 200 Ok")
    @GetMapping(value = "/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id){
        UserDTO userDTO= userService.getUser(id);
        return  ResponseEntity.ok(userDTO);
    }

    @Operation(
            summary = "Get All Users REST API",
            description = "Read All Users From Database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 Ok"
    )
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        List<UserDTO> userDTOList = userService.getUsers();
        return ResponseEntity.ok(userDTOList);
    }

    @Operation(summary = "Update User REST API",
                description = "Updating Existing User in Database")
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 Ok"

    )
    @PutMapping(value = "/{id}")
    public ResponseEntity<UserDTO> updateUser(@RequestBody @Valid  UserDTO userDTO,@PathVariable Long id){
        userDTO.setId(id);
        UserDTO updatedUserDTO = userService.updateUser(userDTO);
        return ResponseEntity.ok(updatedUserDTO);
    }

    @Operation(
            summary = "Delete User REST API",
            description = "Delete User from Database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 Ok"
    )
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.ok("User Deleted whose id is: "+id);
    }
/*
    @ExceptionHandler(value = ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleResourceNotFound(ResourceNotFoundException exception, WebRequest request){
       ErrorDetails errorDetails =  new ErrorDetails(
               LocalDateTime.now(),
               exception.getMessage(),
               request.getDescription(true),
               "USER_NOT_FOUND"
       );
       return  new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);
    }

 */
}
