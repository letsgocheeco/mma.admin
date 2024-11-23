package org.helmo.mma.admin.views;

import org.helmo.mma.admin.presentations.ValidationView;

/**
 * Classe MainErrorView.
 * Cette classe implémente l'interface ErrorView et fournit des
 * méthodes pour afficher des messages d'erreur à l'utilisateur.
 */
public class MainValidationView implements ValidationView {

    @Override
    public void invalidInput() {
        System.out.println("\nChoix non valide...\n");
    }

    @Override
    public void noArgumentsFound() {
        System.out.print("Argument requis dir manquant ou incorrect\n");
    }

    @Override
    public void invalidEstimatedLength() {
        System.out.println("\nLa duree estimee ne correspond pas au format attendu...\n");
    }

    @Override
    public void invalidRoomId() {
        System.out.println("\nL'identifiant de la salle est introuvable...\n");
    }

    @Override
    public void invalidClientId() {
        System.out.println("\nL'identifiant du client est introuvable...\n");
    }

    @Override
    public void invalidDate() {
        System.out.println("\nVous ne respectez pas le format de date attendu... (YYYY-MM-DD)\n");
    }

    @Override
    public void invalidTime() {
        System.out.println("\nVous ne respectez pas le format heure-minute attendu... (HH:MM)\n");
    }

    @Override
    public void invalidNumberOfPeople() {
        System.out.println("\nLe nombre de personne doit être supérieur à 0...\n");
    }

    @Override
    public void roomIsNotAvaliable() {
        System.out.println("\nLa salle choisie est occupee pour le crenaux indique...\n");
    }

    @Override
    public void roomCapacityIsTooLow() {
        System.out.println("\nLa salle choisie ne peut pas accueillir autant de personnes...\n");
    }

    @Override
    public void noReservationFound() {
        System.out.println("\nAucune correspondance trouvee...\n");
    }
}
