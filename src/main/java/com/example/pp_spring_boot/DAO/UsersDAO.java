package com.example.pp_spring_boot.DAO;

import com.example.pp_spring_boot.model.User;

import java.util.List;

public interface UsersDAO {

    List<User> getAllUsers();

    User getUserById(long id);

    void saveNewUser(User user);

    void updateUser(User userUpdate);

    void deleteUserById(long id);
}
