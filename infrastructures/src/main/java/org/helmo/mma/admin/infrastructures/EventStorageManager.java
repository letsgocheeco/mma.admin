package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.Event;
import org.helmo.mma.admin.domains.EventManager;
import org.helmo.mma.admin.domains.Service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * Classe qui implémente l'interface {@link EventManager} et gère le stockage des événements dans la base de données.
 * Elle permet d'effectuer des transactions et de lire et écrire des événements et leurs services associés dans la base de données.
 */
public class EventStorageManager implements EventManager {

    private final Connection con;
    private final EventDao eventDao;
    private final ServiceDao serviceDao;
    private final EventServiceDao eventServiceDao;
    private final EventMapper eventMapper;

    /**
     * Constructeur de la classe {@link EventStorageManager}.
     * Initialise les composants nécessaires pour gérer les événements et les services associés dans la base de données.
     *
     * @param con la connexion à la base de données.
     */
    public EventStorageManager(Connection con) {
        this.con = con;
        this.eventDao = new EventDao(con);
        this.serviceDao = new ServiceDao(con);
        this.eventServiceDao = new EventServiceDao(con);
        this.eventMapper = new EventMapper();
    }

    /**
     * Démarre une transaction SQL en désactivant l'auto-commit de la connexion.
     * Cela permet de contrôler manuellement la validation ou l'annulation des transactions.
     */
    private void beginTransaction() {
        try {
            con.setAutoCommit(false);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Commit la transaction en cours, validant ainsi toutes les modifications dans la base de données.
     * Réactive l'auto-commit de la connexion après avoir validé les changements.
     */
    private void commitTransaction() {
        try {
            con.commit();
            con.setAutoCommit(true);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Annule la transaction en cours, annulant toutes les modifications effectuées dans la base de données.
     * Réactive l'auto-commit de la connexion après l'annulation.
     */
    private void rollbackTransaction() {
        try {
            con.rollback();
            con.setAutoCommit(true);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Récupère tous les événements de la base de données, ainsi que leurs services associés.
     * Cette méthode utilise les DAOs pour obtenir les données, puis les mappe en objets {@link Event}.
     *
     * @return une liste d'objets {@link Event} représentant les événements et leurs services associés.
     */
    @Override
    public List<Event> read() {
        List<EventDto> events = eventDao.findAll();
        List<EventServiceDto> eventsServices = eventServiceDao.findAll();
        List<Service> existingServices = serviceDao.read();
        return eventMapper.mapDtoToEvent(events, eventsServices, existingServices);
    }

    /**
     * Enregistre un événement dans la base de données, ainsi que ses services associés.
     * Utilise des transactions pour garantir la cohérence des données. En cas d'erreur, la transaction est annulée.
     *
     * @param event l'objet {@link Event} à enregistrer dans la base de données.
     */
    @Override
    public void write(Event event) {
        var dtoEvent = eventMapper.mapEventDto(event);
        var dtoEventServices = eventMapper.mapEventServiceDtos(event);
        try {
            beginTransaction();
            eventDao.insert(dtoEvent);
            for (var service : dtoEventServices) {
                eventServiceDao.insert(service.idReservation(), service.idService());
            }
            commitTransaction();
        } catch (Exception e) {
            rollbackTransaction();
            e.printStackTrace();
        }
    }
}
