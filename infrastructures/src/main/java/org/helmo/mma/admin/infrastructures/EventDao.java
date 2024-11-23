package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.Event;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsable de l'accès aux données des événements dans la base de données.
 * Cette classe permet de récupérer, insérer et manipuler les événements dans la table {@code reservation}.
 */
public class EventDao {
    private final Connection con;

    /**
     * Constructeur de la classe {@link EventDao}.
     * Initialise la connexion à la base de données pour effectuer des opérations SQL.
     *
     * @param con la connexion à la base de données.
     */
    public EventDao(Connection con) {
        this.con = con;
    }

    /**
     * Récupère tous les événements présents dans la base de données.
     * Exécute une requête SQL pour obtenir tous les événements de la table {@code reservation}.
     *
     * @return une liste d'objets {@link EventDto} représentant les événements récupérés.
     */
    public List<EventDto> findAll() {
        String query = "SELECT * FROM reservation";
        List<EventDto> events = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                events.add(new EventDto(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getDate("date").toLocalDate(),
                        rs.getTime("start").toLocalTime(),
                        rs.getTime("end").toLocalTime(),
                        rs.getString("idRoom"),
                        rs.getString("idUser")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }

    /**
     * Insère un nouvel événement dans la base de données.
     * Exécute une requête SQL pour ajouter un événement dans la table {@code reservation}.
     *
     * @param event l'événement à insérer dans la base de données sous forme d'un objet {@link EventDto}.
     */
    public void insert(EventDto event) {
        String query = "INSERT INTO reservation VALUES(?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, event.id());
            ps.setString(2, event.title());
            ps.setDate(3, Date.valueOf(event.date()));
            ps.setTime(4, Time.valueOf(event.start()));
            ps.setTime(5, Time.valueOf(event.end()));
            ps.setString(6, event.idRoom());
            ps.setString(7, event.idUser());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException();
        }
    }
}
