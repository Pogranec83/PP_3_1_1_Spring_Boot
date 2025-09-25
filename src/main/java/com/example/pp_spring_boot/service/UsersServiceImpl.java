package web.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import web.DAO.UsersDAO;
import web.model.User;

import java.util.List;

@Transactional
@Service
public class UsersServiceImpl implements UsersService {

    private final UsersDAO usersDAO;

    public UsersServiceImpl(UsersDAO usersDAO) {
        this.usersDAO = usersDAO;
    }

    @Override
    public List<User> getAllUsers() {
        return usersDAO.getAllUsers();
    }
    @Override
    public User getUserById(long id) {
        return usersDAO.getUserById(id);
    }

    @Override
    public void saveNewUser(User user) {
        usersDAO.saveNewUser(user);
    }

    @Override
    public void updateUser(User userUpdate) {
        usersDAO.updateUser(userUpdate);
    }

    @Override
    public void deleteUserById(long id) {
        usersDAO.deleteUserById(id);
    }
}
