package com.code.unittest.service;

import com.code.unittest.enity.User;
import com.code.unittest.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;


    public UserServiceImpl(UserRepository userRepository){
        this.userRepository=userRepository;
    }



    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUser(long id) {
       return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User Not Found" + id));
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);

    }

    @Override
    public List<User> getAllUsers() {
       return userRepository.findAll();

    }

    @Override
    public User updateUser(User user) {
        User existingUser = userRepository.findById(user.getId()).orElseThrow(() -> new RuntimeException("User Not Found: " + user.getId()));
        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        return userRepository.save(existingUser);

    }

    @Override
    public void deleteUser(User user) {
        userRepository.delete(user);

    }
}
