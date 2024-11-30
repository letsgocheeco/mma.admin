package org.helmo.mma.admin.infrastructures;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe permettant d'initialiser une connexion à une base de données MySQL.
 * Cette classe contient les informations nécessaires pour établir une connexion
 * à la base de données via JDBC.
 */
public class DbManager {

    private final String url;
    private final String username;
    private final String password;

    /**
     * Constructeur de la classe {@link DbManager}.
     * Initialise les paramètres nécessaires pour la connexion à la base de données.
     *
     * @param url l'URL de la base de données.
     * @param username le nom d'utilisateur pour la connexion à la base de données.
     * @param password le mot de passe pour la connexion à la base de données.
     */
    public DbManager(String url, String username, String password) {
        this.url = "jdbc:mysql://" + url + "/" + username;
        this.username = username;
        this.password = password;
    }

    /**
     * Initialise la connexion à la base de données.
     *
     * @return un objet {@link Connection} représentant la connexion à la base de données,
     *         ou {@code null} si la connexion échoue.
     */
    public Connection init() {
        try {
            var connection = DriverManager.getConnection(url, username, password);
            if (connection != null && connection.isValid(2)) {
                return connection;
            }
        } catch (SQLException ignored) {
        }
        return null;
    }
}
