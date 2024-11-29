package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.User;
import org.helmo.mma.admin.domains.UserReader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe qui implémente l'interface {@link UserReader} et permet de lire les utilisateurs depuis la base de données.
 * Elle contient des méthodes pour exécuter des requêtes SQL et retourner des objets {@link User}.
 */
public class UserDao implements UserReader {

    private final Connection con;

    /**
     * Constructeur de la classe {@link UserDao}.
     * Initialise la connexion à la base de données pour effectuer les opérations de lecture des utilisateurs.
     *
     * @param con la connexion à la base de données.
     */
    public UserDao(Connection con) {
        this.con = con;
    }

    /**
     * Récupère tous les utilisateurs depuis la base de données.
     * Exécute une requête SQL pour obtenir les informations de chaque utilisateur et les mappe en objets {@link User}.
     *
     * @return une liste d'objets {@link User} représentant tous les utilisateurs de la base de données.
     */
    @Override
    public List<User> read() {
        String query = "SELECT * FROM member";
        List<User> users = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                users.add(new User(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // En cas d'erreur, afficher la pile d'erreurs
        }
        return users;
    }
}
