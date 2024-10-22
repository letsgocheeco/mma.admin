/*
 * This source file is an example
 */
package org.helmo.mma.admin.views;
import org.helmo.mma.admin.presentations.View;

import java.util.Scanner;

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
    public void eventWasAdded() {
        System.out.println("\nLa reunion a ete ajoutee au calendrier\n");
    }

    @Override
    public void invalidEstimatedLength() {
        System.out.println("\nLa duree estimee ne correspond pas au format attendu...\n");
    }

    @Override
    public void displayProposal(String[] infoProposal) {
        System.out.println("Salle : " + infoProposal[0] + ", Date : " + infoProposal[1] + ", Heure de debut : " + infoProposal[2] + ", Heure de fin : " + infoProposal[3]);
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
    public void noReservationFound() {
        System.out.println("\nAucune correspondance trouvee...\n");
    }

    @Override
    public void displayReservation(String[] infoReservation) {
        System.out.println("Salle : " + infoReservation[0]);
        System.out.println(infoReservation[1] + " de " + infoReservation[2] + " a " + infoReservation[3]);
        System.out.println("Description : " + infoReservation[4]);
        System.out.println("Responsable : " + infoReservation[5] + "(" + infoReservation[6] + ", " + infoReservation[7] + ")");
    }

    @Override
    public String[] askSuggestReservation() {
        String[] reservation = new String[3];
        System.out.print("Date ? (Format YYYY-MM-DD) (Pas de date inferieur a la date de ce jour)");
        reservation[0] = scanner.nextLine();
        System.out.print("Nombre de personnes ? ");
        reservation[1] = scanner.nextLine();
        System.out.print("Duree estimee ? (Format HH:MM) ");
        reservation[2] = scanner.nextLine();
        return reservation;
    }

    @Override
    public void invalidInput() {
        System.out.println("\nChoix non valide...\n");
    }

    private void askReservationDate(String[] reservation) {
        System.out.print("Date ? (Format YYYY-MM-DD) (Pas de date inferieur a la date de ce jour)");
        reservation[0] = scanner.nextLine();
    }

    private void askReservationRoomId(String[] reservation) {
        System.out.print("Identifiant de la salle ? ");
        reservation[1] = scanner.nextLine();
    }

    private void askReservationStartTime(String[] reservation) {
        System.out.print("Heure de debut ? (Format HH:MM) (Entre 8h et 16h30, Crenaux de 30min)");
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
        System.out.print("Date ? (Format YYYY-MM-DD) (Pas de date inferieur a la date de ce jour)");
        reservation[2] = scanner.nextLine();
    }

    private void askNewReservationStartTime(String[] reservation) {
        System.out.print("Heure de debut ? (Format HH:MM) (Entre 8h et 16h30, Crenaux de 30min)");
        reservation[3] = scanner.nextLine();
    }

    private void askNewReservationEndTime(String[] reservation) {
        System.out.print("Heure de fin ? (Format HH:MM) (Entre 8h et 16h30, Crenaux de 30min)");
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
}
