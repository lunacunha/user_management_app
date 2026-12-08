package com.luna.backend.repository;
import com.luna.backend.model.User;
import java.util.List;

public interface UserRepository {
    List<User> listAllUsers();
    User addNewUser(User user);
    User findUserByID(int id);
    void removeUser(int id);
}

