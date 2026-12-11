package com.luna.backend.repository;

import com.luna.backend.model.User;

import java.util.ArrayList;
import java.util.List;

public class InMemoryUserRepository implements UserRepository{

    private List<User> users = new ArrayList<>();
    private int nextId = 1; //guarda o prox id disponivel

    @Override
    public List<User> listAllUsers() {
        return new ArrayList<>(users); //aqui devolvemos copia da lista para evitar que outras classes alterem diretamente a lista original
    }

    @Override
    public void addNewUser(User user) {
        user.setId(nextId);
        nextId++;
        users.add(user);
    }

    @Override
    public User findUserByID(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    @Override
    public void removeUser(int id) {
        User user = findUserByID(id);
        users.remove(user);


    }
}
