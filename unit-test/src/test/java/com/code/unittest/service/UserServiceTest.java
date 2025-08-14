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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;

    @BeforeEach
    void setup(){
        user = new User();
        user.setName("Alex");
        user.setEmail("Alex@gmail.com");
    }

    @Test
    void saveTest(){
        //Arrange
        when(userRepository.save(any(User.class))).thenReturn(user);

        //Act
        User savedUser = userService.saveUser(user);

        //Assert
        assertThat(savedUser.getName()).isEqualTo(user.getName());
        assertThat(savedUser).isEqualTo(user);
    }

    @Test
    void testFindById(){
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User foundUser = userService.getUser(1l);

        assertThat(foundUser.getName()).isEqualTo(user.getName());
        verify(userRepository,times(1)).findById(1l);
    }

    @Test
    void testFindByEmail(){

    }



}
