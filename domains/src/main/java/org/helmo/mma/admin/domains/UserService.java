package org.helmo.mma.admin.domains;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un dépôt d'utilisateurs.
 *
 * <p>La classe {@code UserRepository} est responsable de la gestion des utilisateurs,
 * en permettant de lire des utilisateurs à partir d'un fichier et de récupérer des
 * informations sur ces utilisateurs.</p>
 */
public class UserService {
    private final UserReader userReader;
    private final List<User> users;

    public UserService(UserReader userReader) {
        this.userReader = userReader;
        this.users = userReader.read();
    }

    /**
     * Récupère la liste des utilisateurs.
     *
     * @return une nouvelle liste d'utilisateurs
     */
    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public User getUser(String userId) {
        for (User user : this.users) {
            if (user.id().equals(userId)) {
                return user;
            }
        }
        return null;
    }
}
