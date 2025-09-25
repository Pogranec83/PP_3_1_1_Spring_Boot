package com.example.pp_spring_boot.service;

import com.example.pp_spring_boot.model.User;

import java.util.List;

public interface UsersService {

    List<User> getAllUsers();

    User getUserById(long id);

    void saveNewUser(User user);

    void updateUser(User userUpdate);

    void deleteUserById(long id);

}
