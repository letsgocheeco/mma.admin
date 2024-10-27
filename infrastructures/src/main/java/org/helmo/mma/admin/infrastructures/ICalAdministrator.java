package org.helmo.mma.admin.infrastructures;

import net.fortuna.ical4j.data.CalendarBuilder;
import net.fortuna.ical4j.data.CalendarOutputter;
import net.fortuna.ical4j.data.ParserException;
import net.fortuna.ical4j.model.*;
import net.fortuna.ical4j.model.component.VEvent;
import net.fortuna.ical4j.model.property.*;
import org.helmo.mma.admin.domains.CalendarAdministrator;
import org.helmo.mma.admin.domains.Event;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Administrateur pour la gestion des fichiers iCalendar (ICal) contenant des événements.
 *
 * <p>La classe {@code ICalAdministrator} permet de lire et d'écrire des fichiers ICal
 * pour gérer les événements dans un calendrier.</p>
 */
public class ICalAdministrator implements CalendarAdministrator {

    private final String calPath;

    /**
     * Crée un nouvel objet {@code ICalAdministrator}.
     *
     * @param calPath le chemin du fichier iCalendar à lire/écrire
     */
    public ICalAdministrator(String calPath) {
        this.calPath = calPath;
    }

    /**
     * Lit le fichier iCalendar et renvoie une liste d'événements.
     *
     * @return une liste d'événements extraits du fichier
     */
    @Override
    public List<Event> readFile() {
        List<Event> events = new ArrayList<>();
        try (var fis = Files.newInputStream(Paths.get(calPath))) {
            if (fis.available() == 0) {
                return events;
            }
            CalendarBuilder builder = new CalendarBuilder();
            Calendar calendar = builder.build(fis);
            events = this.readEvents(calendar);
        } catch (IOException | ParserException e) {
            e.printStackTrace();
        }
        return events;
    }

    /**
     * Écrit une liste d'événements dans le fichier iCalendar.
     *
     * @param events la liste des événements à écrire dans le fichier
     */
    @Override
    public void writeFile(List<Event> events) {
        var calendar = writeEvents(events);
        try (var fos = Files.newOutputStream(Paths.get(calPath))) {
            CalendarOutputter outputter = new CalendarOutputter();
            outputter.output(calendar, fos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Crée un fichier iCalendar s'il n'existe pas encore.
     */
    @Override
    public void writeCalendarIfNotExists() {
        if (!Files.exists(Paths.get(calPath))) {
            this.writeFile(new ArrayList<Event>());
        }
    }

    /**
     * Crée un calendrier à partir d'une liste d'événements.
     *
     * @param events la liste des événements à ajouter au calendrier
     * @return le calendrier avec les événements ajoutés
     */
    private Calendar writeEvents(List<Event> events) {
        Calendar calendar = new Calendar();
        for (Event event : events) {
            VEvent vEvent = createVEvent(event);
            calendar.add(vEvent);
        }
        return calendar;
    }

    /**
     * Crée un événement VEvent à partir d'un objet Event.
     *
     * @param event l'événement à convertir en VEvent
     * @return l'objet VEvent créé
     */
    private VEvent createVEvent(Event event) {
        VEvent vEvent = new VEvent();
        vEvent.add(new Uid());
        vEvent.add(new Summary(event.title()));
        vEvent.add(new Location(event.idRoom()));
        vEvent.add(new DtStart<>(formatDateTime(event.date(), event.start())));
        vEvent.add(new DtEnd<>(formatDateTime(event.date(), event.end())));
        vEvent.add(new Organizer(event.clientEmail()));
        return vEvent;
    }

    /**
     * Formate une date et une heure en chaîne de caractères pour l'iCalendar.
     *
     * @param date la date à formater
     * @param time l'heure à formater
     * @return la chaîne formatée au format iCalendar
     */
    private String formatDateTime(LocalDate date, LocalTime time) {
        ZonedDateTime zonedDateTime = date.atTime(time).atZone(ZoneId.of("UTC"));
        return zonedDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'"));
    }

    /**
     * Lit les événements d'un calendrier iCalendar et les convertit en objets Event.
     *
     * @param calendar le calendrier contenant les événements
     * @return une liste d'événements
     */
    private List<Event> readEvents(Calendar calendar) {
        List<Event> events = new ArrayList<>();
        for (Component component : calendar.getComponents(Component.VEVENT)) {
            VEvent event = (VEvent) component;
            String title = getTitle(event);
            String idRoom = getIdRoom(event);
            String organizerMail = getOrganizerMail(event);
            LocalDate date = getDate(event);
            LocalTime startTime = getStartTime(event);
            LocalTime endTime = getEndTime(event);

            // Ajoute l'événement à la collection s'il ne contient pas de valeurs nulles
            if (checkDateNotNull(date, startTime, endTime) && checkEventInfoNotNull(title, idRoom, organizerMail)) {
                events.add(new Event(title, date, startTime, endTime, idRoom, organizerMail));
            }
        }
        return events;
    }

    private boolean checkEventInfoNotNull(String title, String idRoom, String organizerMail) {
        return title != null && idRoom != null && organizerMail != null;
    }

    private boolean checkDateNotNull(LocalDate date, LocalTime start, LocalTime end) {
        return date != null && start != null && end != null;
    }

    /**
     * Récupère l'identifiant de la salle d'un événement.
     *
     * @param event l'événement dont on souhaite récupérer l'identifiant de la salle
     * @return l'identifiant de la salle ou null si non disponible
     */
    private String getIdRoom(VEvent event) {
        Optional<Location> location = event.getLocation();
        return location.map(Location::getValue).orElse(null);
    }

    /**
     * Récupère le titre d'un événement.
     *
     * @param event l'événement dont on souhaite récupérer le titre
     * @return le titre de l'événement ou null si non disponible
     */
    private String getTitle(VEvent event) {
        Optional<Summary> summary = event.getSummary();
        return summary.map(Summary::getValue).orElse(null);
    }

    /**
     * Récupère l'adresse email de l'organisateur d'un événement.
     *
     * @param event l'événement dont on souhaite récupérer l'adresse email de l'organisateur
     * @return l'adresse email de l'organisateur ou null si non disponible
     */
    private String getOrganizerMail(VEvent event) {
        Optional<Organizer> organizer = event.getOrganizer();
        return organizer.map(Organizer::getValue).orElse(null);
    }

    /**
     * Récupère la date de début d'un événement.
     *
     * @param event l'événement dont on souhaite récupérer la date de début
     * @return la date de début de l'événement ou null si non disponible
     */
    private static LocalDate getDate(VEvent event) {
        Optional<DtStart<Temporal>> optionalStart = event.getDateTimeStart();
        if (optionalStart.isPresent()) {
            DtStart<Temporal> dtStart = optionalStart.get();
            return LocalDate.from(dtStart.getDate());
        } else {
            return null;
        }
    }

    /**
     * Récupère l'heure de début d'un événement.
     *
     * @param event l'événement dont on souhaite récupérer l'heure de début
     * @return l'heure de début de l'événement ou null si non disponible
     */
    private static LocalTime getStartTime(VEvent event) {
        Optional<DtStart<Temporal>> optionalStart = event.getDateTimeStart();
        if (optionalStart.isPresent()) {
            DtStart<Temporal> dtStart = optionalStart.get();
            return LocalTime.from(dtStart.getDate());
        } else {
            return null;
        }
    }

    /**
     * Récupère l'heure de fin d'un événement.
     *
     * @param event l'événement dont on souhaite récupérer l'heure de fin
     * @return l'heure de fin de l'événement ou null si non disponible
     */
    private static LocalTime getEndTime(VEvent event) {
        Optional<DtEnd<Temporal>> optionalEnd = event.getDateTimeEnd();
        if (optionalEnd.isPresent()) {
            DtEnd<Temporal> dtEnd = optionalEnd.get();
            return LocalTime.from(dtEnd.getDate());
        } else {
            return null;
        }
    }
}
