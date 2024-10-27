package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Classe utilitaire pour vérifier les entrées et valider les informations liées aux réservations.
 */
public class InputChecker {

    /**
     * Vérifie si l'identifiant de la salle est valide en le comparant avec la liste des salles.
     *
     * @param rooms  la liste des salles
     * @param roomId l'identifiant de la salle à vérifier
     * @return vrai si l'identifiant de la salle existe, sinon faux
     */
    public static boolean checkRoomId(List<Room> rooms, String roomId) {
        for (Room room : rooms) {
            if (roomId.equals(room.id())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Vérifie si l'identifiant de l'utilisateur est valide en le comparant avec la liste des utilisateurs.
     *
     * @param users  la liste des utilisateurs
     * @param userId l'identifiant de l'utilisateur à vérifier
     * @return vrai si l'identifiant de l'utilisateur existe, sinon faux
     */
    public static boolean checkClientId(List<User> users, String userId) {
        for (User user : users) {
            if (userId.equals(user.id())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Vérifie si la date est au format correct et si elle est valide.
     *
     * @param dateString la date à vérifier
     * @return vrai si la date est valide, sinon faux
     */
    public static boolean checkDate(String dateString) {
        if (!dateString.matches("^\\d{4}-\\d{2}-\\d{2}$") && !isDateInLetters(dateString)) {
            return false;
        }
        if (isDateInLetters(dateString)) {
            return true;
        }
        LocalDate date = parseDate(dateString);
        return !date.isBefore(LocalDate.now()) || date.equals(LocalDate.now());
    }

    /**
     * Vérifie si la date est spécifiée sous forme de chaîne de caractères.
     *
     * @param dateString la date à vérifier
     * @return vrai si la date est en lettres, sinon faux
     */
    public static boolean isDateInLetters(String dateString) {
        String tomorrowDate = "date de demain";
        String afterTomorrowDate = "date d'apres-demain";
        return tomorrowDate.equalsIgnoreCase(dateString) || afterTomorrowDate.equalsIgnoreCase(dateString);
    }


    /**
     * Vérifie si les horaires de début et de fin sont valides.
     *
     * @param dateString      la date de l'événement
     * @param startTimeString l'heure de début
     * @param endTimeString   l'heure de fin
     * @return vrai si les horaires sont valides, sinon faux
     */
    public static boolean checkStartTimeAndEndTime(String dateString, String startTimeString, String endTimeString) {
        if (!startTimeString.matches("^(0[0-9]|1[0-9]|2[0-3]):(00|30)$") || !endTimeString.matches("^(0[0-9]|1[0-9]|2[0-3]):(00|30)$")) {
            return false;
        }
        LocalDate date = parseDate(dateString);
        LocalTime startTime = LocalTime.parse(startTimeString);
        LocalTime endTime = LocalTime.parse(endTimeString);
        return !LocalDate.now().equals(date) || (startTime.isAfter(LocalTime.now()) && endTime.isAfter(startTime));
    }

    /**
     * Vérifie si le nombre de personnes est valide.
     *
     * @param numberOfPeopleString le nombre de personnes sous forme de chaîne
     * @return vrai si le nombre est supérieur à zéro, sinon faux
     */
    public static boolean checkNumberOfPeople(String numberOfPeopleString) {
        int nbPeople = -1;
        try {
            nbPeople = Integer.parseInt(numberOfPeopleString);
        } catch (NumberFormatException ignored) {
            // Ignorer l'exception
        }
        return nbPeople > 0;
    }

    /**
     * Vérifie si la salle est disponible pour la réservation.
     *
     * @param events          la liste des événements existants
     * @param infoReservation les informations de réservation
     * @return vrai si la salle est disponible, sinon faux
     */
    public static boolean checkRoomAvaliable(List<Event> events, String[] infoReservation) {
        String roomId = infoReservation[0];
        LocalDate date = parseDate(infoReservation[2]);
        LocalTime startTime = LocalTime.parse(infoReservation[3]);
        LocalTime endTime = LocalTime.parse(infoReservation[4]);

        for (Event event : events) {
            if (event.idRoom().equals(roomId) &&
                    event.date().equals(date) &&
                    startTime.isBefore(event.end()) && endTime.isAfter(event.start())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Vérifie si la capacité de la salle est suffisante pour le nombre de personnes spécifié.
     *
     * @param rooms          la liste des salles
     * @param infoReservation les informations de réservation
     * @return vrai si la salle a une capacité suffisante, sinon faux
     */
    public static boolean checkRoomCapacity(List<Room> rooms, String[] infoReservation) {
        String roomId = infoReservation[0];
        int capacity = Integer.parseInt(infoReservation[6]);
        for (Room room : rooms) {
            if (roomId.equals(room.id()) && room.capacity() < capacity) {
                return false;
            }
        }
        return true;
    }

    /**
     * Vérifie si l'heure de début est au format correct.
     *
     * @param startTimeString l'heure de début à vérifier
     * @return vrai si l'heure est valide, sinon faux
     */
    public static boolean checkTime(String startTimeString) {
        return startTimeString.matches("^(0[0-9]|1[0-9]|2[0-3]):(00|30)$");
    }

    /**
     * Analyse une date à partir d'une chaîne de caractères.
     *
     * @param dateString la date sous forme de chaîne
     * @return la date au format LocalDate
     */
    public static LocalDate parseDate(String dateString) {
        String tomorrowDate = "date de demain";
        if (InputChecker.isDateInLetters(dateString)) {
            if (tomorrowDate.equalsIgnoreCase(dateString)) {
                return LocalDate.now().plusDays(1);
            } else {
                return LocalDate.now().plusDays(2);
            }
        }
        return LocalDate.parse(dateString);
    }


    /**
     * Analyse une heure à partir d'une chaîne de caractères.
     *
     * @param timeString l'heure sous forme de chaîne
     * @return l'heure au format LocalTime
     */
    public static LocalTime parseTime(String timeString) {
        return LocalTime.parse(timeString);
    }

    /**
     * Vérifie si la durée estimée est au format correct.
     *
     * @param estimatedLengthString la durée estimée à vérifier
     * @return vrai si le format est valide, sinon faux
     */
    public static boolean checkEstimatedLength(String estimatedLengthString) {
        return estimatedLengthString.matches("^(0[0-7]:00|0[0-7]:30|08:00)$");
    }
}
