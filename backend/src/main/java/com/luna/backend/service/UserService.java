package com.luna.backend.service;

import com.luna.backend.model.User;
import com.luna.backend.repository.UserRepository;

import java.util.List;
import java.util.NoSuchElementException;

public class UserService {

    private final UserRepository userRepository; //final porque não queremos substituir o repo depois de inicializado

    public UserService(UserRepository repository) {
        this.userRepository = repository;
    }

    public List<User> listAllUsers() {
        return userRepository.listAllUsers(); // não precisamos de new ArrayList porque o repo já devolve copia da lista
    }

    public void addNewUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("user cannot be null");
        }
        String name = user.getName();
        String email = user.getEmail();
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name cannot be empty");
        }
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("email is not valid");
        }
        if (isEmailAlreadyInUse(email)) {
            throw new IllegalArgumentException("this email is already in use");
        }
        userRepository.addNewUser(user);
    }

    private boolean isValidEmail(String email) {
        if (email != null && !email.isBlank()
            && email.indexOf("@") == email.lastIndexOf("@")
            && email.indexOf("@") > 0 && email.lastIndexOf(".") > email.lastIndexOf("@")+1
            && email.lastIndexOf(".") != email.length()-1 && !email.contains(" ")) {
            return true;
        }
        return false;
    }

    private boolean isEmailAlreadyInUse(String email) {
        List<User> users = userRepository.listAllUsers();
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) { //equalsIgnoreCase em vez de equals para considerar duplicados A@gmail.com e a@gmail.com
                return true;
            }
        }
        return false;
    }

    public User findUserByID(int id) {
        User user = userRepository.findUserByID(id);
        if (user == null) {
            throw new NoSuchElementException("id does not exist");
        }
        return user;
    }

    public void removeUser(int id) {
        findUserByID(id);
        userRepository.removeUser(id);
    }
}
