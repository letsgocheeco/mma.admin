package org.helmo.mma.admin.views;

import org.helmo.mma.admin.presentations.View;

import java.util.List;
import java.util.Scanner;

/**
 * Classe représentant la vue principale de l'application.
 *
 * <p>Cette classe implémente l'interface {@link View} et fournit des méthodes
 * pour interagir avec l'utilisateur via la console, gérer les réservations,
 * et afficher les informations pertinentes.</p>
 */
public class MainView implements View {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void displayGrid(String[][] grid, String date) {
        System.out.println("Disponibilites du " + date);
        for (String[] row : grid) {
            for (String cell : row) {
                System.out.printf("%-10s", cell);
            }
            System.out.println();
        }
    }

    @Override
    public String displayMenu() {
        System.out.println("MENU");
        System.out.println("1. Afficher les disponibilites du lendemain");
        System.out.println("2. Encoder une reservation");
        System.out.println("3. Consulter une reservation");
        System.out.println("4. Chercher une salle disponible");
        System.out.println("5. Quitter");
        System.out.println("Votre Choix ?");
        return scanner.nextLine();
    }

    @Override
    public String[] askNewReservation() {
        String[] reservation = new String[7];
        askNewReservationRoomId(reservation);
        askNewReservationClientId(reservation);
        askNewReservationDate(reservation);
        askNewReservationStartTime(reservation);
        askNewReservationEndTime(reservation);
        askNewReservationDescription(reservation);
        askNewReservationNumberOfPeople(reservation);
        return reservation;
    }

    @Override
    public void eventWasAdded() {
        System.out.println("\nLa reunion a ete ajoutee au calendrier\n");
    }

    @Override
    public void displayProposal(String[] infoProposal) {
        System.out.println("Salle : " + infoProposal[0] + ", Date : " + infoProposal[1] + ", Heure de debut : " + infoProposal[2] + ", Heure de fin : " + infoProposal[3]);
    }

    @Override
    public String[] askNewReservationServices(List<String> stringServices) {
        String[] reservationServices = new String[stringServices.size()];
        askNewReservationServices(reservationServices, stringServices);
        return reservationServices;
    }

    @Override
    public void displayErrorMessage(String errorMessage) {
        System.err.println(errorMessage);
    }

    @Override
    public String[] askReservation() {
        String[] reservation = new String[3];
        askReservationDate(reservation);
        askReservationRoomId(reservation);
        askReservationStartTime(reservation);
        return reservation;
    }

    @Override
    public void displayReservation(String[] infoReservation, List<String> services) {
        System.out.println("Salle : " + infoReservation[0] + " (Cap. " + infoReservation[1] + ")");
        System.out.println(infoReservation[2] + ", de " + infoReservation[3] + " a " + infoReservation[4]);
        System.out.println("Description : " + infoReservation[5]);
        System.out.println("Responsable : " + infoReservation[6] + "(" + infoReservation[7] + ", " + infoReservation[8] + ")");
        if (services.isEmpty()) {
            return;
        }
        System.out.print("Services prevus : ");
        for (int i = 0; i < services.size() - 1; i++) {
            System.out.print(services.get(i) + ", ");
        }
        System.out.println(services.getLast());
    }

    @Override
    public String[] askSuggestReservation() {
        String[] reservation = new String[3];
        System.out.print("Date ? (Format YYYY-MM-DD) (Pas de date inferieur a la date de ce jour) ");
        reservation[0] = scanner.nextLine();
        System.out.print("Nombre de personnes ? ");
        reservation[1] = scanner.nextLine();
        System.out.print("Duree estimee ? (Format HH:MM) ");
        reservation[2] = scanner.nextLine();
        return reservation;
    }

    private void askReservationDate(String[] reservation) {
        System.out.print("Date ? (Format YYYY-MM-DD) (Pas de date inferieur a la date de ce jour) ");
        reservation[0] = scanner.nextLine();
    }

    private void askReservationRoomId(String[] reservation) {
        System.out.print("Identifiant de la salle ? ");
        reservation[1] = scanner.nextLine();
    }

    private void askReservationStartTime(String[] reservation) {
        System.out.print("Heure de debut ? (Format HH:MM) (Entre 8h et 16h30, Crenaux de 30min) ");
        reservation[2] = scanner.nextLine();
    }

    private void askNewReservationRoomId(String[] reservation) {
        System.out.print("Identifiant de la salle ? ");
        reservation[0] = scanner.nextLine();
    }

    private void askNewReservationClientId(String[] reservation) {
        System.out.print("Matricule du client ? ");
        reservation[1] = scanner.nextLine();
    }

    private void askNewReservationDate(String[] reservation) {
        System.out.print("Date ? (Format YYYY-MM-DD) (Pas de date inferieur a la date de ce jour) ");
        reservation[2] = scanner.nextLine();
    }

    private void askNewReservationStartTime(String[] reservation) {
        System.out.print("Heure de debut ? (Format HH:MM) (Entre 8h et 16h30, Crenaux de 30min) ");
        reservation[3] = scanner.nextLine();
    }

    private void askNewReservationEndTime(String[] reservation) {
        System.out.print("Heure de fin ? (Format HH:MM) (Entre 8h et 16h30, Crenaux de 30min) ");
        reservation[4] = scanner.nextLine();
    }

    private void askNewReservationDescription(String[] reservation) {
        System.out.print("Description ? ");
        reservation[5] = scanner.nextLine();
    }

    private void askNewReservationNumberOfPeople(String[] reservation) {
        System.out.print("Nombre de personnes ? ");
        reservation[6] = scanner.nextLine();
    }

    private void askNewReservationServices(String[] reservationServices, List<String> stringServices) {
        int i = 0;
        for (String service : stringServices) {
            System.out.print("Souhaitez-vous beneficier du service suivant : " + service + " (O)ui ou (N)on ? ");
            reservationServices[i] = scanner.nextLine();
            i++;
        }
    }
}
