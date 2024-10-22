package org.helmo.mma.admin.domains;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class InputChecker {

    public static boolean checkRoomId(List<Room> rooms, String roomId) {
        for (Room room : rooms) {
            if (roomId.equals(room.id())) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkClientId(List<User> users, String userId) {
        for (User user : users) {
            if (userId.equals(user.id())) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkDate(String dateString) {
        if (!dateString.matches("^\\d{4}-\\d{2}-\\d{2}$") && !isDateInLetters(dateString)) {
            return false;
        }
        if (isDateInLetters(dateString)) {
            return true;
        }
        LocalDate date = parseDate(dateString);
        return !date.isBefore(LocalDate.now()) | date.equals(LocalDate.now());
    }

    public static boolean isDateInLetters(String dateString) {
        return dateString.equalsIgnoreCase("date de demain") || dateString.equalsIgnoreCase("date d'apres-demain");
    }

    public static boolean checkStartTimeAndEndTime(String dateString, String startTimeString, String endTimeString) {
        if (!startTimeString.matches("^(0[0-9]|1[0-9]|2[0-3]):(00|30)$") || !endTimeString.matches("^(0[0-9]|1[0-9]|2[0-3]):(00|30)$")) {
            return false;
        }
        LocalDate date = parseDate(dateString);
        LocalTime startTime = LocalTime.parse(startTimeString);
        LocalTime endTime = LocalTime.parse(endTimeString);
        return !LocalDate.now().equals(date) || (startTime.isAfter(LocalTime.now()) && endTime.isAfter(startTime));
    }

    public static boolean checkNumberOfPeople(String numberOfPeopleString) {
        int nbPeople = -1;
        try {
            nbPeople = Integer.parseInt(numberOfPeopleString);
        } catch (NumberFormatException ignored) {

        }
        return nbPeople > 0;
    }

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

    public static boolean checkTime(String startTimeString) {
        return startTimeString.matches("^(0[0-9]|1[0-9]|2[0-3]):(00|30)$");
    }

    public static LocalDate parseDate(String dateString) {
        if (InputChecker.isDateInLetters(dateString)) {
            if (dateString.equalsIgnoreCase("date de demain")) {
                return LocalDate.now().plusDays(1);
            }
            if (dateString.equalsIgnoreCase("date d'apres-demain")) {
                return LocalDate.now().plusDays(2);
            }
        }
        return LocalDate.parse(dateString);
    }

    public static LocalTime parseTime(String timeString) {
        return LocalTime.parse(timeString);
    }

    public static boolean checkEstimatedLength(String estimatedLengthString) {
        return estimatedLengthString.matches("^(0[0-7]:00|0[0-7]:30|08:00)$");
    }
}
