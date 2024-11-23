package org.helmo.mma.admin.presentations;

/**
 * Interface ErrorView.
 * Cette interface définit les méthodes pour afficher des messages d'erreur
 * lors de l'interaction de l'utilisateur avec l'application
 */
public interface ValidationView {

    /**
     * Affiche un message indiquant que l'entrée de l'utilisateur est invalide.
     */
    void invalidInput();

    /**
     * Affiche un message indiquant que l'identifiant de la salle est invalide.
     */
    void invalidRoomId();

    /**
     * Affiche un message indiquant que l'identifiant du client est invalide.
     */
    void invalidClientId();

    /**
     * Affiche un message indiquant que la date saisie est invalide.
     */
    void invalidDate();

    /**
     * Affiche un message indiquant que l'heure saisie est invalide.
     */
    void invalidTime();

    /**
     * Affiche un message indiquant que le nombre de personnes est invalide.
     */
    void invalidNumberOfPeople();

    /**
     * Affiche un message indiquant que la salle n'est pas disponible.
     */
    void roomIsNotAvaliable();

    /**
     * Affiche un message indiquant que la capacité de la salle est trop faible.
     */
    void roomCapacityIsTooLow();

    /**
     * Affiche un message indiquant que la durée estimée est invalide.
     */
    void invalidEstimatedLength();

    /**
     * Affiche un message indiquant qu'aucun argument n'a été trouvé.
     */
    void noArgumentsFound();

    /**
     * Affiche un message indiquant qu'aucune réservation n'a été trouvée.
     */
    void noReservationFound();
}
