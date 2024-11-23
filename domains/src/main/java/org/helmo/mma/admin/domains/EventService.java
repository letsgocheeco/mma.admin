package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/** Permet de faire du traitement sur les évenements
 */
public class EventService {

    private final EventManager eventManager;
    private final List<Event> events;

    /** Construit un service d'évenements
     *
     * @param eventManager reader/writer d'évenements
     */
    public EventService(EventManager eventManager) {
        this.eventManager = eventManager;
        this.events = eventManager.read();
    }

    /**
     * Renvoie la liste des événements en mémoire.
     *
     * @return la liste des événements
     */
    public List<Event> getEvents() {
        return new ArrayList<>(events);
    }

    /**
     * Vérifie si un événement est prévu à une date et un créneau horaire donnés dans une salle spécifique.
     *
     * @param date      la date de l'événement
     * @param timeSlot  le créneau horaire de l'événement
     * @param roomId    l'identifiant de la salle
     * @return          vrai si un événement est prévu dans cette salle au créneau donné, sinon faux
     */
    public boolean eventAt(LocalDate date, LocalTime timeSlot, String roomId) {
        for (Event event : events) {
            if (isSameDate(event, date) && isSameRoom(event, roomId) && isWithinTimeSlot(event, timeSlot)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Renvoie l'événement prévu à une date, un horaire et une salle spécifiques.
     *
     * @param date   la date de l'événement
     * @param start  l'heure de début de l'événement
     * @param roomId l'identifiant de la salle
     * @return       l'événement correspondant, ou null s'il n'y en a pas
     */
    public Event getEventAt(LocalDate date, LocalTime start, String roomId) {
        for (Event event : events) {
            if (isSameDate(event, date) && isSameRoom(event, roomId) && isWithinTimeSlot(event, start)) {
                return event;
            }
        }
        return null;
    }

    public void addEvent(Event ev) {
        events.add(ev);
        eventManager.write(ev);
    }

    public int getMaxId() {
        int maxId = 0;
        for (Event event : events) {
            maxId = Math.max(maxId, event.id());
        }
        return maxId;
    }

    // Méthodes utilitaires privées
    private boolean isSameDate(Event event, LocalDate date) {
        return event.date().equals(date);
    }

    private boolean isSameRoom(Event event, String roomId) {
        return event.idRoom().equals(roomId);
    }

    private boolean isWithinTimeSlot(Event event, LocalTime timeSlot) {
        return event.start().equals(timeSlot) || (timeSlot.isAfter(event.start()) && timeSlot.isBefore(event.end()));
    }
}
