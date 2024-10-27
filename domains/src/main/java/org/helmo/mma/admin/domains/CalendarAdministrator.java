package org.helmo.mma.admin.domains;

import java.util.List;

/**
 * Interface pour la gestion des opérations sur le fichier de calendrier,
 * notamment la lecture et l'écriture d'événements.
 */
public interface CalendarAdministrator {

    /**
     * Lit le fichier de calendrier et renvoie la liste des événements.
     *
     * @return liste des événements présents dans le calendrier
     */
    List<Event> readFile();

    /**
     * Écrit une liste d'événements dans le fichier de calendrier.
     *
     * @param events liste des événements à enregistrer
     */
    void writeFile(List<Event> events);

    /**
     * Crée le fichier de calendrier s'il n'existe pas déjà.
     */
    void writeCalendarIfNotExists();
}
