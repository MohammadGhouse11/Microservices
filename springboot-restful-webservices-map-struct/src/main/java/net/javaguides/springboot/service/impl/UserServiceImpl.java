package net.javaguides.springboot.service.impl;

import net.javaguides.springboot.dto.UserDTO;
import net.javaguides.springboot.entity.User;
import net.javaguides.springboot.mapper.AutoUserMapper;
import net.javaguides.springboot.mapper.UserMapper;
import net.javaguides.springboot.repository.UserRepository;
import net.javaguides.springboot.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private ModelMapper modelMapper;

    public UserServiceImpl(UserRepository userRepository,ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper=modelMapper;
    }


    @Override
    public UserDTO createUser(UserDTO userDTO) {
        //User user = UserMapper.mapToEnity(userDTO);
        //  User user = modelMapper.map(userDTO, User.class);
        User user = AutoUserMapper.MAPPER.mapToUser(userDTO);
        User savedUser = userRepository.save(user);
        //UserDTO savedDto = UserMapper.mapToDto(savedUser);
        //UserDTO savedDto = modelMapper.map(savedUser, UserDTO.class);
        UserDTO savedDto = AutoUserMapper.MAPPER.mapToUserDTO(savedUser);
        return savedDto;
    }

    @Override
    public UserDTO getUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() ->
                new RuntimeException("User not Found: " + id));
       // UserDTO userDTO = UserMapper.mapToDto(user);
       // UserDTO userDTO = modelMapper.map(user, UserDTO.class);
        UserDTO userDTO = AutoUserMapper.MAPPER.mapToUserDTO(user);
        return userDTO;
    }

    @Override
    public List<UserDTO> getUsers() {
        List<User> userList = userRepository.findAll();
        // return userList.stream().map(x->UserMapper.mapToDto(x)).toList();
        // return userList.stream().map(UserMapper::mapToDto).collect(Collectors.toList());
        // return  userList.stream().map(x->modelMapper.map(x,UserDTO.class)).toList();
            return  userList.stream().map(x->AutoUserMapper.MAPPER.mapToUserDTO(x)).toList();
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO){
        //User user = UserMapper.mapToEnity(userDTO);
        //  User user = modelMapper.map(userDTO, User.class);
        User user = AutoUserMapper.MAPPER.mapToUser(userDTO);
        User existingUser=  userRepository.findById(user.getId()).orElseThrow(()->
                new RuntimeException("User not Found: "+user.getId()));
    existingUser.setEmail(user.getEmail());
    existingUser.setFirstName(user.getFirstName());
    existingUser.setLastName(user.getLastName());
        User updatedUser = userRepository.save(existingUser);
       // UserDTO dto = UserMapper.mapToDto(updatedUser);
       //  UserDTO dto = modelMapper.map(updatedUser, UserDTO.class);
        UserDTO dto = AutoUserMapper.MAPPER.mapToUserDTO(updatedUser);
        return dto;
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.findById(id).orElseThrow(()->
                new RuntimeException("User not Found: "+id));
        userRepository.deleteById(id);
    }
}
