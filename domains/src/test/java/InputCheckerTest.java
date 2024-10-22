import org.helmo.mma.admin.domains.Event;
import org.helmo.mma.admin.domains.InputChecker;
import org.helmo.mma.admin.domains.Room;
import org.helmo.mma.admin.domains.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

class InputCheckerTest {

    @Test
    void testCheckRoomId_ValidId() {
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("room1", "Conference Room", 10));
        rooms.add(new Room("room2", "Meeting Room", 20));

        boolean result = InputChecker.checkRoomId(rooms, "room1");

        assertTrue(result);
    }

    @Test
    void testCheckRoomId_InvalidId() {
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("room1", "Conference Room", 10));

        boolean result = InputChecker.checkRoomId(rooms, "room3");

        assertFalse(result);
    }

    @Test
    void testCheckClientId_ValidId() {
        List<User> users = new ArrayList<>();
        users.add(new User("user1", "John", "Doe", "john.doe@example.com"));
        users.add(new User("user2", "Jane", "Smith", "jane.smith@example.com"));

        boolean result = InputChecker.checkClientId(users, "user1");

        assertTrue(result);
    }

    @Test
    void testCheckClientId_InvalidId() {
        List<User> users = new ArrayList<>();
        users.add(new User("user1", "John", "Doe", "john.doe@example.com"));

        boolean result = InputChecker.checkClientId(users, "user3");

        assertFalse(result);
    }

    @Test
    void testCheckDate_ValidDate() {
        boolean result = InputChecker.checkDate(LocalDate.now().toString());

        assertTrue(result);
    }

    @Test
    void testCheckDate_InvalidDateFormat() {
        boolean result = InputChecker.checkDate("2024-15-1");

        assertFalse(result);
    }

    @Test
    void testCheckTime_ValidTime() {
        boolean result = InputChecker.checkStartTimeAndEndTime(LocalDate.now().plusDays(1).toString(), "10:00", "11:00");

        assertTrue(result);
    }

    @Test
    void testCheckTime_InvalidStartTime() {
        boolean result = InputChecker.checkStartTimeAndEndTime(LocalDate.now().toString(), "25:00", "11:00");

        assertFalse(result);
    }

    @Test
    void testCheckNumberOfPeople_ValidNumber() {
        boolean result = InputChecker.checkNumberOfPeople("5");

        assertTrue(result);
    }

    @Test
    void testCheckNumberOfPeople_InvalidNumber() {
        boolean result = InputChecker.checkNumberOfPeople("0");

        assertFalse(result);
    }

    @Test
    void testCheckRoomAvailable_ValidAvailability() {
        // Préparation : liste d'événements
        List<Event> events = new ArrayList<>();
        events.add(new Event("1", "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(12, 0), "room1", "user@example.com"));

        // Info de réservation
        String[] infoReservation = {"room1", "user1", LocalDate.now().toString(), "09:00", "10:00", "0", "0"};

        // Action : vérifier la disponibilité d'une salle
        boolean result = InputChecker.checkRoomAvaliable(events, infoReservation);

        // Vérification : doit retourner true
        assertTrue(result);
    }

    @Test
    void testCheckRoomAvailable_InvalidAvailability() {
        // Préparation : liste d'événements
        List<Event> events = new ArrayList<>();
        events.add(new Event("1", "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(12, 0), "room1", "user@example.com"));

        // Info de réservation
        String[] infoReservation = {"room1", "user1", LocalDate.now().toString(), "10:00", "11:30", "0", "0"};

        // Action : vérifier la disponibilité d'une salle
        boolean result = InputChecker.checkRoomAvaliable(events, infoReservation);

        // Vérification : doit retourner false
        assertFalse(result);
    }

    @Test
    void testCheckRoomCapacity_ValidCapacity() {
        // Préparation : liste de salles
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("room1", "Conference Room", 10));

        // Info de réservation
        String[] infoReservation = {"room1", "user1", LocalDate.now().toString(), "10:00", "11:00", "0", "5"};

        // Action : vérifier la capacité de la salle
        boolean result = InputChecker.checkRoomCapacity(rooms, infoReservation);

        // Vérification : doit retourner true
        assertTrue(result);
    }

    @Test
    void testCheckRoomCapacity_InvalidCapacity() {
        // Préparation : liste de salles
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("room1", "Conference Room", 10));

        // Info de réservation
        String[] infoReservation = {"room1", "user1", LocalDate.now().toString(), "10:00", "11:00", "0", "15"};

        // Action : vérifier la capacité de la salle
        boolean result = InputChecker.checkRoomCapacity(rooms, infoReservation);

        // Vérification : doit retourner false
        assertFalse(result);
    }
}
