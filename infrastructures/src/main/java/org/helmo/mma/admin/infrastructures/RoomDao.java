package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.Room;
import org.helmo.mma.admin.domains.RoomReader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe qui implémente l'interface {@link RoomReader} et permet de lire les informations des chambres depuis la base de données.
 * Elle contient des méthodes pour exécuter des requêtes SQL et retourner des objets {@link Room}.
 */
public class RoomDao implements RoomReader {

    private final Connection con;

    /**
     * Constructeur de la classe {@link RoomDao}.
     * Initialise la connexion à la base de données pour effectuer les opérations de lecture des chambres.
     *
     * @param con la connexion à la base de données.
     */
    public RoomDao(Connection con) {
        this.con = con;
    }

    /**
     * Récupère toutes les chambres depuis la base de données.
     * Exécute une requête SQL pour obtenir les informations de chaque chambre et les mappe en objets {@link Room}.
     *
     * @return une liste d'objets {@link Room} représentant toutes les chambres de la base de données.
     */
    @Override
    public List<Room> read() {
        String query = "SELECT * FROM room";
        List<Room> rooms = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rooms.add(new Room(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getInt("capacity")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // En cas d'erreur, afficher la pile d'erreurs
        }
        return rooms;
    }
}
