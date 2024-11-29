package org.helmo.mma.admin.presentations;

import java.util.List;

/**
 * Interface représentant la vue de l'application.
 *
 * <p>Cette interface définit les méthodes que la classe de présentation peut utiliser
 * pour interagir avec l'utilisateur, afficher des informations et gérer les entrées.</p>
 */
public interface View {

    /**
     * Affiche la grille des réservations pour une date donnée.
     *
     * @param grid la grille à afficher
     * @param date la date pour laquelle la grille est affichée
     */
    void displayGrid(String[][] grid, String date);

    /**
     * Affiche le menu principal et retourne l'entrée de l'utilisateur.
     *
     * @return l'entrée de l'utilisateur sous forme de chaîne de caractères
     */
    String displayMenu();



    /**
     * Demande à l'utilisateur de saisir les informations pour une nouvelle réservation.
     *
     * @return un tableau contenant les informations de réservation
     */
    String[] askNewReservation();

    /**
     * Affiche un message indiquant qu'un événement a été ajouté avec succès.
     */
    void eventWasAdded();

    /**
     * Demande à l'utilisateur de saisir les informations d'une réservation.
     *
     * @return un tableau contenant les informations de réservation
     */
    String[] askReservation();


    /**
     * Affiche les informations d'une réservation donnée.
     *
     * @param infoReservation un tableau contenant les informations de la réservation à afficher
     * @param services
     */
    void displayReservation(String[] infoReservation, List<String> services);

    /**
     * Demande à l'utilisateur de fournir des informations pour suggérer une réservation.
     *
     * @return un tableau contenant les informations pour suggérer une réservation
     */
    String[] askSuggestReservation();


    /**
     * Affiche une proposition de réservation à l'utilisateur.
     *
     * @param infoProposal un tableau contenant les informations de la proposition de réservation
     */
    void displayProposal(String[] infoProposal);

    /** Permet d'obtenir la liste des services souhaités pour la réservation en cours d'encodage
     *
     * @param stringServices
     * @return
     */
    String[] askNewReservationServices(List<String> stringServices);

    /** Permet d'afficher un message d'erreur
     *
     * @param errorMessage
     */
    void displayErrorMessage(String errorMessage);
}
