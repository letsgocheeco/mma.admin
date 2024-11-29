package org.helmo.mma.admin.infrastructures;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsable de l'accès aux données des services associés aux événements dans la base de données.
 * Cette classe permet de récupérer et insérer des données dans la table {@code reservation_service}.
 */
public class EventServiceDao {
    private final Connection con;

    /**
     * Constructeur de la classe {@link EventServiceDao}.
     * Initialise la connexion à la base de données pour effectuer des opérations SQL.
     *
     * @param con la connexion à la base de données.
     */
    public EventServiceDao(Connection con) {
        this.con = con;
    }

    /**
     * Récupère tous les services associés aux événements depuis la base de données.
     * Exécute une requête SQL pour obtenir toutes les associations entre événements et services dans la table {@code reservation_service}.
     *
     * @return une liste d'objets {@link EventServiceDto} représentant les associations entre les événements et les services.
     */
    public List<EventServiceDto> findAll() {
        String query = "SELECT * FROM reservation_service";
        List<EventServiceDto> eventServices = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                eventServices.add(new EventServiceDto(rs.getInt("idReservation"), rs.getInt("idService")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return eventServices;
    }

    /**
     * Insère une nouvelle association entre un événement et un service dans la base de données.
     * Exécute une requête SQL pour ajouter un lien entre l'événement et le service dans la table {@code reservation_service}.
     *
     * @param idReservation l'identifiant de l'événement.
     * @param idService l'identifiant du service associé à l'événement.
     */
    public void insert(int idReservation, int idService) {
        String query = "INSERT INTO reservation_service (idReservation, idService) VALUES (?, ?)";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, idReservation);
            ps.setInt(2, idService);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
