package com.anku.electronic.store.controllers;


import com.anku.electronic.store.dtos.ApiResponseMessage;
import com.anku.electronic.store.dtos.PageableResponse;
import com.anku.electronic.store.dtos.UserDto;
import com.anku.electronic.store.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService userService;

    //create User
    @PostMapping("/create")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto){
        UserDto savedUserDto=userService.createUser(userDto);
        return new ResponseEntity<>(savedUserDto, HttpStatus.CREATED);
    }

    //Update User
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateuser(@PathVariable("userId") String userId,@Valid @RequestBody UserDto userdto){
        UserDto updatedUserDto=userService.updateUser(userdto,userId);
        return new ResponseEntity<>(updatedUserDto,HttpStatus.OK);
    }


    //DeleteUser
    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<ApiResponseMessage> deleteUser(@PathVariable("userId") String userId){
        userService.deleteUser(userId);
        ApiResponseMessage message=ApiResponseMessage.builder().
                message("User is deleted Successfully with Id")
                .success(true)
                .status(HttpStatus.OK).build();
        return new ResponseEntity<>(message,HttpStatus.OK);
    }


    //Get All Users --Using Pagination and Sorting
    @GetMapping
    public ResponseEntity<PageableResponse<UserDto>> getAllUsers(@RequestParam(value="pageNumber",defaultValue="0",required=false) int pageNumber,
                                                       @RequestParam(value="pageSize",defaultValue="10",required=false) int pageSize,
                                                       @RequestParam(value="sortBy",defaultValue="name",required=false) String sortBy,
                                                       @RequestParam(value="sortDir",defaultValue="asc",required=false) String sortDir){


        return new ResponseEntity<>(userService.getAllUsers(pageNumber,pageSize,sortBy,sortDir),HttpStatus.OK);
    }

    //Get User By Id
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable("userId") String userId){
        UserDto userDto=userService.getUserById(userId);
        return new ResponseEntity<>(userDto,HttpStatus.OK);
    }

    //Get User By Email
    @GetMapping("/email/{email}")
    public ResponseEntity<UserDto> getUserByEmail(@PathVariable("email") String email){
        return new ResponseEntity<>(userService.getUserByEmail(email),HttpStatus.OK);
    }

    //search user
    @GetMapping("/search/{keywords}")
    public ResponseEntity<List<UserDto>> searchUser(@PathVariable("keywords") String keywords){
        return new ResponseEntity<>(userService.searchUser(keywords),HttpStatus.OK);
    }
}
