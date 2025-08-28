package com.anku.electronic.store.services.impl;

import com.anku.electronic.store.dtos.PageableResponse;
import com.anku.electronic.store.dtos.UserDto;
import com.anku.electronic.store.entities.User;
import com.anku.electronic.store.exceptions.ResourceNotFoundException;
import com.anku.electronic.store.helper.Helper;
import com.anku.electronic.store.repository.UserRepository;
import com.anku.electronic.store.services.UserService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

//for creating it as Spring component

@Service
public class UserServiceImpl implements UserService {

    private Logger log= LoggerFactory.getLogger(UserServiceImpl.class);

    @Value("${user.profile.image.path}")
    private String imagePath;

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
        User user=userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not available for the given user Id"));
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
        User user=userRepo.findById(userId).
                orElseThrow(()->new ResourceNotFoundException("User not found with the provided User id"));

        //delete User Profile Image
        String fullpath=imagePath+user.getImage();
        log.info("Full image path that is Getting deleted {}",fullpath);

        try{
            Path path= Paths.get(fullpath);
            Files.delete(path);
        }
        catch(NoSuchFileException ex){
            log.info("User image not found in folder");
            ex.printStackTrace();
        }
        catch(IOException e){
            e.printStackTrace();
        }
        //deleteUser
        userRepo.delete(user);
    }

    //Implemented Pagination and Sorting also
    @Override
    public PageableResponse<UserDto> getAllUsers(int pageNumber, int pageSize, String sortBy, String sortDir) {

        Sort sort=(sortDir.equalsIgnoreCase("desc"))?(Sort.by(sortBy).descending()):(Sort.by(sortBy).ascending());

        Pageable pageable= PageRequest.of(pageNumber-1,pageSize,sort);
        Page<User> page=userRepo.findAll(pageable);
//        List<User> users=page.getContent();
//        // we have to convert list of Users to list of Dtos
//        List<UserDto> userDtosList=users.stream()
//                .map(user->entityToDto(user)).collect(Collectors.toList());
//        PageableResponse<UserDto> pageableRes=new PageableResponse<>();
//        pageableRes.setContent(userDtosList);
//        pageableRes.setPageNumber(page.getNumber());
//        pageableRes.setPageSize(page.getSize());
//        pageableRes.setTotalElements(page.getTotalElements());
//        pageableRes.setTotalPages(page.getTotalPages());
//        pageableRes.setLastPage(page.isLast());
        PageableResponse<UserDto> pageableRes=Helper.getPageableresponse(page,UserDto.class);
        return pageableRes;
    }

    @Override
    public UserDto getUserById(String userId) {
        User user=userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User id not found !!"));
        return entityToDto(user);
    }

    @Override
    public UserDto getUserByEmail(String email) {
        User user=userRepo.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("User not found with the provided Email!!!! -->"+email));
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
