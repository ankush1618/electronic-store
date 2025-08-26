package com.anku.electronic.store.services;

import com.anku.electronic.store.dtos.PageableResponse;
import com.anku.electronic.store.dtos.UserDto;
import com.anku.electronic.store.entities.User;

import java.util.List;

public interface UserService {

    //create User
    UserDto createUser(UserDto userdto);


    //Update User
    UserDto updateUser(UserDto userdto,String userId);

    //Delete User
    void deleteUser(String userId);

    //get All Users
    PageableResponse<UserDto> getAllUsers(int pageNumber, int pageSize, String sortBy, String sortDir);

    //get User by Id
    UserDto getUserById(String userId);

    //get User by email
    UserDto getUserByEmail(String email);

    //search User by name -- Can be multiple Users with same Name
    List<UserDto> searchUser(String keyword);

    //other user specific functions



}
