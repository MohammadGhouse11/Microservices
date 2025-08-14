package com.code.unittest.service;

import com.code.unittest.enity.User;
import com.code.unittest.repo.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class serviceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;

    @BeforeEach
    void setUp(){
        user= new User();
        user.setName("Bob");
        user.setEmail("Bob@gmail.com");
    }

    @Test
    void testSave(){
        //Arrange
        when(userRepository.save(any(User.class))).thenReturn(user);

        //Act
        User savedUser = userService.saveUser(user);

        //Assert
        assertThat(savedUser).isNotNull();
        assertThat(savedUser.getName()).isEqualTo("Bob");

       // verify(userRepository,times(1)).save(user);

    }

    @Test
    void testFindById(){
      //Arrange
        when(userRepository.findById(1l)).thenReturn(Optional.of(user));
      //Act
        User found = userService.getUser(1l);
      //Assert
      assertThat(found.getName()).isEqualTo("Bob");
    }


    @Test
    void testFindByEmail(){
        when(userRepository.findByEmail("Bob@gmail.com")).thenReturn(Optional.of(user));
        Optional<User> found = userService.getUserByEmail("Bob@gmail.com");
        assertThat(found.get().getName()).isEqualTo("Bob");
    }
    
    @Test
    void testUserNotFound(){
        when(userRepository.findById(1l)).thenReturn(Optional.empty());
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.getUser(1l);
        });
        assertThat(exception.getMessage()).isEqualTo("User Not Found"+1l );
        verify(userRepository,times(1)).findById(1l);
    }

    @Test
    void testDelete(){
   userService.deleteUser(user);
   verify(userRepository,times(1)).delete(user);

    }






}
