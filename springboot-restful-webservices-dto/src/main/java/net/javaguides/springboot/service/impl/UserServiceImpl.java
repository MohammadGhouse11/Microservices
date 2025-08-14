package net.javaguides.springboot.service.impl;

import net.javaguides.springboot.dto.UserDTO;
import net.javaguides.springboot.entity.User;
import net.javaguides.springboot.exception.EmailAlreadyExistsException;
import net.javaguides.springboot.exception.ResourceNotFoundException;
import net.javaguides.springboot.mapper.UserMapper;
import net.javaguides.springboot.repository.UserRepository;
import net.javaguides.springboot.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserDTO createUser(UserDTO userDTO) {
        User user = UserMapper.mapToEnity(userDTO);
        Optional<User> optionalUser = userRepository.findByEmail(user.getEmail());
        if(optionalUser.isPresent()){
            throw new EmailAlreadyExistsException("Email Already Exists: "+userDTO.getEmail());
        }
        User savedUser = userRepository.save(user);
        UserDTO savedDto = UserMapper.mapToDto(savedUser);
        return savedDto;
    }

    @Override
    public UserDTO getUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User","id",id));
                //.orElseThrow(() ->new RuntimeException("User not Found: " + id));
        UserDTO userDTO = UserMapper.mapToDto(user);
        return userDTO;
    }

    @Override
    public List<UserDTO> getUsers() {
        List<User> userList = userRepository.findAll();
        //return userList.stream().map(x->UserMapper.mapToDto(x)).toList();
        return userList.stream().map(UserMapper::mapToDto).collect(Collectors.toList());
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO){
        User user = UserMapper.mapToEnity(userDTO);
        User existingUser=  userRepository.findById(user.getId()).orElseThrow(()->new ResourceNotFoundException("User","id",userDTO.getId()));
               // .orElseThrow(()-> new RuntimeException("User not Found: "+user.getId()));
    existingUser.setEmail(user.getEmail());
    existingUser.setFirstName(user.getFirstName());
    existingUser.setLastName(user.getLastName());
        User updatedUser = userRepository.save(existingUser);
        UserDTO dto = UserMapper.mapToDto(updatedUser);
        return dto;
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User","id",id));
                //.orElseThrow(()-> new RuntimeException("User not Found: "+id));
        userRepository.deleteById(id);
    }
}
