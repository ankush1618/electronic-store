package com.anku.electronic.store.services.impl;

import com.anku.electronic.store.dtos.UserDto;
import com.anku.electronic.store.entities.User;
import com.anku.electronic.store.repository.UserRepository;
import com.anku.electronic.store.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

//for creating it as Spring component
@Service
public class UserServiceImpl implements UserService {

    //property-Field injection
    @Autowired
    UserRepository userRepo;

    @Autowired
    private ModelMapper mapper;

    @Override
    public UserDto createUser(UserDto userdto) {
        //generate Unique Id in String format
        String userId=UUID.randomUUID().toString();
        userdto.setUserId(userId);
        //dto --> entity
        User user=dtoToEntity(userdto);
        User savedUser=userRepo.save(user);
        //entity --->dto
        UserDto newUserDto=entityToDto(savedUser);
        return newUserDto;
    }



    @Override
    public UserDto updateUser(UserDto userdto, String userId) {
        User user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("User not available for the given user Id"));
        user.setName(userdto.getName());
        //Email update optional
        user.setAbout(userdto.getAbout());
        user.setPassword(userdto.getPassword());
        user.setGender(userdto.getGender());
        user.setImage(userdto.getImage());
        userRepo.save(user);
        UserDto userdtoUpdated=entityToDto(user);
        return userdtoUpdated;
    }

    @Override
    public void deleteUser(String userId) {
        User user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("User not found with the provided User id"));
        userRepo.delete(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users=userRepo.findAll();
        // we have to convert list of Users to list of Dtos
        List<UserDto> userDtosList=users.stream()
                .map(user->entityToDto(user)).collect(Collectors.toList());
        return userDtosList;
    }

    @Override
    public UserDto getUserById(String userId) {
        User user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("User id not found !!"));
        return entityToDto(user);
    }

    @Override
    public UserDto getUserByEmail(String email) {
        User user=userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("User not found the provided Email!!!!"));
        return entityToDto(user);
    }


    @Override
    public List<UserDto> searchUser(String keyword) {
        List<User> users=userRepo.findByNameContaining(keyword);
        List<UserDto> userDto=users.stream().map(user->entityToDto(user)).collect(Collectors.toList());
        return userDto;
    }


    private UserDto entityToDto(User savedUser) {
//        UserDto userDto=UserDto.builder().
//                userId(savedUser.getUserId())
//                .name(savedUser.getName())
//                .email(savedUser.getEmail())
//                .password(savedUser.getPassword())
//                .about(savedUser.getAbout())
//                .gender(savedUser.getGender())
//                .image(savedUser.getImage())
//                .build();
        return mapper.map(savedUser,UserDto.class);
    }

    private User dtoToEntity(UserDto userdto) {

//        User user=User.builder().
//                userId(userdto.getUserId())
//                .name(userdto.getName())
//                .email(userdto.getEmail())
//                .password(userdto.getPassword())
//                .about(userdto.getAbout())
//                .gender(userdto.getGender())
//                .image(userdto.getImage())
//                .build();
        return mapper.map(userdto,User.class);
    }

}
