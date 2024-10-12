package org.helmo.mma.admin.domains;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private List<User> users;

    public UserRepository() {
        users = new ArrayList<>();
    }

    public void addUser(int id, String firstName, String lastName, String email) {
        User newUser = new User(id, firstName, lastName, email);
        users.add(newUser);
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

}
