package com.code.unittest.repo;

import com.code.unittest.enity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;


@DataJpaTest
public class UserRepositoryTest {
    @Autowired
    private UserRepository userRepository;

    private User user;

    @BeforeEach
    public void setup(){
        user = new User();
        user.setName("John");
        user.setEmail("John@gmail.com");
        user=userRepository.save(user);
    }

    @Test
    void testSaveUser(){
        User user1= new User();
        user1.setName("Kevin");
        user1.setEmail("Kevin@gmail.com");
        User saved = userRepository.save(user1);
        assertThat(saved).isNotNull();
        assertThat(saved.getName()).isEqualTo("Kevin");
        assertThat(saved.getEmail()).isEqualTo("Kevin@gmail.com");
    }

    @Test
    void testFindById(){
        Optional<User> found = userRepository.findById(user.getId());
        assertThat(found.get().getId()).isGreaterThan(0);
        assertThat(found.get()).isNotNull();
        assertThat(found.get().getName()).isEqualTo("John");
    }


    @Test
    void testFindByEmail(){
        Optional<User> byEmail = userRepository.findByEmail(user.getEmail());
        assertThat(byEmail.get()).isNotNull();
        assertThat(byEmail.get().getEmail()).isEqualTo("John@gmail.com");
    }

    @Test
    void testFindAll(){
        List<User> all = userRepository.findAll();
        assertThat(all).size().isEqualTo(1);
        assertThat(all).isNotNull();
    }




        @Test
    void testUpdate(){
        System.out.println(user);
        user.setName("Maxwell");
        user.setEmail("Maxwell@gmail.com");
            User saved = userRepository.save(user);
            assertThat(saved.getId()).isEqualTo(user.getId());
            assertThat(saved.getEmail()).isEqualTo("Maxwell@gmail.com");
            assertThat(saved.getName()).isEqualTo("Maxwell");
        }

        @Test
    void testDelete(){
        userRepository.delete(user);
            Optional<User> byId = userRepository.findById(user.getId());
            assertThat(byId).isNotPresent();
            assertThat(byId).isEmpty();
            assertThat(userRepository.findAll()).size().isEqualTo(0);
            assertThat(userRepository.findAll()).hasSize(0);
        }

}
