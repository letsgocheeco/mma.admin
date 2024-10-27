package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Gère les événements en interagissant avec un {@link CalendarAdministrator} pour lire, écrire et gérer
 * les événements stockés dans le calendrier.
 */
public class EventRepository {

    private final CalendarAdministrator calendarAdministrator;
    private List<Event> events;

    /**
     * Initialise le dépôt d'événements avec un administrateur de calendrier.
     *
     * @param calendarAdministrator l'administrateur de calendrier pour gérer les événements
     */
    public EventRepository(CalendarAdministrator calendarAdministrator) {
        this.calendarAdministrator = calendarAdministrator;
        this.events = new ArrayList<>();
    }

    /**
     * Lit les événements depuis le calendrier et les charge en mémoire.
     */
    public void readEventsFromCalendar() {
        events = calendarAdministrator.readFile();
    }

    /**
     * Écrit la liste d'événements actuelle dans le calendrier.
     */
    private void writeEventsToCalendar() {
        calendarAdministrator.writeFile(this.events);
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
     * Crée le fichier de calendrier s'il n'existe pas encore.
     */
    public void writeCalendarIfNotExists() {
        calendarAdministrator.writeCalendarIfNotExists();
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

    /**
     * Ajoute un nouvel événement à la liste et met à jour le calendrier.
     *
     * @param title       le titre de l'événement
     * @param date        la date de l'événement
     * @param slot       l'heure de début et de fin de l'événement
     * @param idRoom      l'identifiant de la salle
     * @param clientEmail l'email du client associé
     */
    public void addEvent(String title, LocalDate date, Slot slot, String idRoom, String clientEmail) {
        events.add(new Event(title, date, slot.start(), slot.end(), idRoom, clientEmail));
        this.writeEventsToCalendar();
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
