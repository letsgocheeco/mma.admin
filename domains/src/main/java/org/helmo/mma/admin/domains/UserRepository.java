package org.helmo.mma.admin.domains;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private final FileAdministrator fileAdministrator;
    private List<User> users;

    public UserRepository(FileAdministrator fileAdministrator) {
        this.fileAdministrator = fileAdministrator;
        this.users = new ArrayList<>();
    }

    public void readUsersFromFile() {
        this.users = fileAdministrator.readUserFile();
    }

    public List<User> getUsers() {
        return this.users;
    }

    public String getEmail(String id) {
        for (User user : this.users) {
            if (user.id().equals(id)) {
                return user.email();
            }
        }
        return null;
    }

    public User getUser(String email) {
        for (User user : this.users) {
            if (user.email().equals(email)) {
                return user;
            }
        }
        return null;
    }
}
