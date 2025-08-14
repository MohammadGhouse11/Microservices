package com.code.unittest.repo;

import com.code.unittest.enity.User;
import org.assertj.core.api.Assertions;
import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;


@DataJpaTest
public class RepoTest {

    @Autowired
    private UserRepository userRepository;

    private User user;

    @BeforeEach
    void setup(){
        user= new User();
        user.setName("John");
        user.setEmail("John@gmail.com");
        System.out.println("Before each: "+user);
        user = userRepository.save(user);
    }

    @Test
    void testSave(){
        User user1 = new User();
        user1.setName("Paul");
        user1.setEmail("Paul@gmail.com");
        User saved = userRepository.save(user1);
        assertThat(saved.getName()).isEqualTo("Paul");
        assertThat(saved.getId()).isGreaterThan(0);
    }

    @Test
    void testFindById(){
        Optional<User> byId = userRepository.findById(user.getId());
        assertThat(byId.get()).isNotNull();
        assertThat(byId.get().getId()).isGreaterThan(0);
    }


    @Test
    void testFindAll(){
        List<User> all = userRepository.findAll();
        assertThat(all).isNotNull();
        assertThat(all.size()).isEqualTo(1);
    }


    @Test
    void findByEmail(){
        Optional<User> byEmail = userRepository.findByEmail(user.getEmail());
        assertThat(byEmail.get()).isNotNull();
        assertThat(byEmail.get().getName()).isEqualTo("John");
    }

    @Test
    void testUpdate(){
        System.out.println(user);
        user.setEmail("Tom@gmail.com");
        user.setName("Tom");
        User saved=userRepository.save(user);
        System.out.println(saved);
        assertThat(saved.getName()).isEqualTo("Tom");
        assertThat(saved.getId()).isEqualTo(user.getId());
    }

    @Test
    void testDelete(){
        userRepository.delete(user);
        Optional<User> byId = userRepository.findById(user.getId());
        assertThat(byId).isNotPresent();
        assertThat(byId).isEmpty();
        assertThat(userRepository.findAll().size()).isEqualTo(0);
        assertThat(userRepository.findAll()).hasSize(0);
    }
}
