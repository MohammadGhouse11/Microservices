package net.javaguides.springboot.service.impl;

import net.javaguides.springboot.entity.User;
import net.javaguides.springboot.repository.UserRepository;
import net.javaguides.springboot.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public User createUser(User user) {
      return userRepository.save(user);
    }

    @Override
    public User getUser(Long id) {
        return userRepository.findById(id).orElseThrow(()->
                new RuntimeException("User not Found: "+id));
    }

    @Override
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(User user){
   User existingUser=  userRepository.findById(user.getId()).orElseThrow(()->
                new RuntimeException("User not Found: "+user.getId()));
    existingUser.setEmail(user.getEmail());
    existingUser.setFirstName(user.getFirstName());
    existingUser.setLastName(user.getLastName());
    return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.findById(id).orElseThrow(()->
                new RuntimeException("User not Found: "+id));
        userRepository.deleteById(id);
    }
}
