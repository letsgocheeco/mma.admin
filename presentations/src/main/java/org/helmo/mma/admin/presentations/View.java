package org.helmo.mma.admin.presentations;

public interface View {

    void displayGrid(String[][] grid, String date);
    String displayMenu();
    void invalidInput();
    String[] askNewReservation();
    void invalidRoomId();
    void invalidClientId();
    void invalidDate();
    void invalidTime();
    void invalidNumberOfPeople();
    void roomIsNotAvaliable();
    void roomCapacityIsTooLow();
    void eventWasAdded();
    String[] askReservation();
    void noReservationFound();
    void displayReservation(String[] infoReservation);
    String[] askSuggestReservation();
    void invalidEstimatedLength();
    void displayProposal(String[] infoProposal);
}
