package org.helmo.mma.admin.domains;

/**
 * Exception qui est levée lorsqu'aucun événement n'a été trouvé pour une recherche spécifique.
 * Elle hérite de la classe {@link Exception}.
 */
public class EventNotFoundException extends Exception {

    /**
     * Constructeur de l'exception {@code EventNotFoundException}.
     * Ce constructeur initialise l'exception avec un message par défaut
     */
    public EventNotFoundException() {
        super("Aucune correspondance trouvee...");
    }
}

