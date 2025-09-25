package web.service;

import web.model.User;

import java.util.List;

public interface UsersService {

    List<User> getAllUsers();

    User getUserById(long id);

    void saveNewUser(User user);

    void updateUser(User userUpdate);

    void deleteUserById(long id);

}
