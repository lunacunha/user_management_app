package com.luna.backend.repository;

import com.luna.backend.model.User;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InMemoryUserRepositoryTest {

    @Test
    void listAllUsersShouldReturnEmptyList() {
        InMemoryUserRepository repository = new InMemoryUserRepository();
        assertTrue(repository.listAllUsers().isEmpty());
    }

    @Test
    void addNewUserShouldReturnListWithOneUser() {
        InMemoryUserRepository repository = new InMemoryUserRepository();
        User user = new User();
        repository.addNewUser(user);
        assertTrue(repository.listAllUsers().contains(user) && repository.listAllUsers().size()==1);
    }

    @Test
    void addTwoUsersAndTheIDsMustBeDiff() {
        InMemoryUserRepository repository = new InMemoryUserRepository();
        User user1 = new User();
        User user2 = new User();
        repository.addNewUser(user1);
        repository.addNewUser(user2);
        int id1 = user1.getId();
        int id2 = user2.getId();
        assertTrue(id1!=id2);
    }

    @Test
    void findExistingID() {
        InMemoryUserRepository repository = new InMemoryUserRepository();
        User user = new User();
        repository.addNewUser(user);
        assertTrue(repository.findUserByID(user.getId())!=null);
    }

    @Test
    void findNonExistingID() {
        InMemoryUserRepository repository = new InMemoryUserRepository();
        User user = new User();
        assertTrue(repository.findUserByID(user.getId())==null);
    }

    @Test
    void removeUserShouldReturnUserIsNull() {
        InMemoryUserRepository repository = new InMemoryUserRepository();
        User user = new User();
        repository.addNewUser(user);
        int id = user.getId();
        repository.removeUser(id);
        assertTrue(repository.findUserByID(id) == null);
    }

    @Test
    void removeNonExistingIDShouldNotReturnError() {
        InMemoryUserRepository repository = new InMemoryUserRepository();
        User user = new User();
        int id = user.getId();
        assertDoesNotThrow(() -> repository.removeUser(id));
    }

    @Test
    void addUserAfterRemovingShouldReturnDiffIDs() {
        InMemoryUserRepository repository = new InMemoryUserRepository();
        User user1 = new User();
        User user2 = new User();
        repository.addNewUser(user1);
        int id1 = user1.getId();
        repository.removeUser(id1);
        repository.addNewUser(user2);
        int id2 = user2.getId();
        assertTrue(id1 != id2);
    }

    @Test
    void changeInstancedListShouldNotChangeOriginalList() {
        InMemoryUserRepository repository = new InMemoryUserRepository();
        User user = new User();
        repository.addNewUser(user);
        List<User> first_copy_from_users = repository.listAllUsers();
        first_copy_from_users.clear();
        List<User> second_copy_from_users = repository.listAllUsers();
        assertTrue(!first_copy_from_users.contains(user) && second_copy_from_users.contains(user));
    }
}
