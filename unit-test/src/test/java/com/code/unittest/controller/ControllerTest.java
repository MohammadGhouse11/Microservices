package com.code.unittest.controller;

import com.code.unittest.enity.User;
import com.code.unittest.service.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.catalina.core.ApplicationContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest
public class ControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    private User user;

    @BeforeEach
    void setup(){
        user= new User();
        user.setName("Bob");
        user.setEmail("Bob@gmail.com");
        user.setId(1l);
    }

    @Test
    void getUser() throws Exception {
        when(userService.getUser(1l)).thenReturn(user);

      mockMvc.perform(MockMvcRequestBuilders.get("/api/users/1"))
              .andExpect(status().isOk())
              .andExpect(jsonPath("$.name").value("Bob"));
    }

    @Test
    void getAll() throws Exception {
        User user1 = new User();
        user1.setId(2l);
        user1.setEmail("Alice@gmail.com");
        user1.setName("Alice");

        List<User> users = Arrays.asList(user,user1);

        when(userService.getAllUsers()).thenReturn(users);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void saveUser() throws Exception {
        when(userService.saveUser(any(User.class))).thenReturn(user);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Bob"));

    }

    @Test
    void testDelete() throws Exception {
        doNothing().when(userService).deleteUser(any(User.class));
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk());
        verify(userService,times(1)).deleteUser(any(User.class));
    }


}
