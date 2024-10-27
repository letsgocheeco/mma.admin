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
public class UserRepository {
    private final FileAdministrator fileAdministrator;
    private List<User> users;

    /**
     * Crée un nouvel objet {@code UserRepository}.
     *
     * @param fileAdministrator l'administrateur de fichiers utilisé pour lire les données des utilisateurs
     */
    public UserRepository(FileAdministrator fileAdministrator) {
        this.fileAdministrator = fileAdministrator;
        this.users = new ArrayList<>();
    }

    /**
     * Lit les utilisateurs à partir du fichier et met à jour la liste d'utilisateurs.
     */
    public void readUsersFromFile() {
        this.users = fileAdministrator.readUserFile();
    }

    /**
     * Récupère la liste des utilisateurs.
     *
     * @return une nouvelle liste d'utilisateurs
     */
    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    /**
     * Récupère l'adresse e-mail d'un utilisateur par son identifiant.
     *
     * @param id l'identifiant de l'utilisateur
     * @return l'adresse e-mail de l'utilisateur, ou {@code null} si l'utilisateur n'est pas trouvé
     */
    public String getEmail(String id) {
        for (User user : this.users) {
            if (user.id().equals(id)) {
                return user.email();
            }
        }
        return null;
    }

    /**
     * Récupère un utilisateur par son adresse e-mail.
     *
     * @param email l'adresse e-mail de l'utilisateur
     * @return l'utilisateur correspondant à l'adresse e-mail, ou {@code null} si l'utilisateur n'est pas trouvé
     */
    public User getUser(String email) {
        for (User user : this.users) {
            if (user.email().equals(email)) {
                return user;
            }
        }
        return null;
    }
}
