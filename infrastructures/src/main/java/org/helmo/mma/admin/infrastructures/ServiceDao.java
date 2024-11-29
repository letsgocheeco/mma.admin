package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.Service;
import org.helmo.mma.admin.domains.ServiceReader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe qui implémente l'interface {@link ServiceReader} et permet de lire les services depuis la base de données.
 * Elle contient des méthodes pour exécuter des requêtes SQL et retourner des objets {@link Service}.
 */
public class ServiceDao implements ServiceReader {

    private final Connection con;

    /**
     * Constructeur de la classe {@link ServiceDao}.
     * Initialise la connexion à la base de données pour effectuer les opérations de lecture des services.
     *
     * @param con la connexion à la base de données.
     */
    public ServiceDao(Connection con) {
        this.con = con;
    }

    /**
     * Récupère tous les services depuis la base de données.
     * Exécute une requête SQL pour obtenir les informations de chaque service et les mappe en objets {@link Service}.
     *
     * @return une liste d'objets {@link Service} représentant tous les services de la base de données.
     */
    @Override
    public List<Service> read() {
        String query = "select * from service";
        List<Service> services = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                services.add(new Service(
                        rs.getInt("id"),
                        rs.getString("description")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // En cas d'erreur, afficher la pile d'erreurs
        }
        return services;
    }
}
