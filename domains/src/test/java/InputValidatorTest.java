import org.helmo.mma.admin.domains.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InputValidatorTest {

    private InputValidator inputValidator;

    @BeforeEach
    public void setUp() {
        inputValidator = new InputValidator();
    }

    // Test pour la méthode checkRoomId
    @Test
    public void givenExistingRoomId_whenCheckRoomIdCalled_thenReturnTrue() {
        // Arrange
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("Room1", "Conference Room", 20));
        String roomId = "Room1";

        // Act
        boolean result = inputValidator.checkRoomId(rooms, roomId);

        // Assert
        assertTrue(result, "Expected to find the existing room ID.");
    }

    @Test
    public void givenNonExistingRoomId_whenCheckRoomIdCalled_thenReturnFalse() {
        // Arrange
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("Room1", "Conference Room", 20));
        String roomId = "Room2";

        // Act
        boolean result = inputValidator.checkRoomId(rooms, roomId);

        // Assert
        assertFalse(result, "Expected not to find the non-existing room ID.");
    }

    // Test pour la méthode checkClientId
    @Test
    public void givenExistingClientId_whenCheckClientIdCalled_thenReturnTrue() {
        // Arrange
        List<User> users = new ArrayList<>();
        users.add(new User("User1", "John Doe", "john.doe@example.com"));
        String userId = "User1";

        // Act
        boolean result = inputValidator.checkClientId(users, userId);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenNonExistingClientId_whenCheckClientIdCalled_thenReturnFalse() {
        // Arrange
        List<User> users = new ArrayList<>();
        users.add(new User("User1", "John Doe", "john.doe@example.com"));
        String userId = "User2";

        // Act
        boolean result = inputValidator.checkClientId(users, userId);

        // Assert
        assertFalse(result);
    }

    // Test pour la méthode checkDate
    @Test
    public void givenValidDateString_whenCheckDateCalled_thenReturnTrue() {
        // Arrange
        String validDateString = "2025-10-29";

        // Act
        boolean result = inputValidator.checkDate(validDateString);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenInvalidDateString_whenCheckDateCalled_thenReturnFalse() {
        // Arrange
        String invalidDateString = "20244-02-30"; // Invalid date

        // Act
        boolean result = inputValidator.checkDate(invalidDateString);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenDateInLetters_whenCheckDateCalled_thenReturnTrue() {
        // Arrange
        String dateString = "date de demain";

        // Act
        boolean result = inputValidator.checkDate(dateString);

        // Assert
        assertTrue(result);
    }

    // Test pour la méthode checkStartTimeAndEndTime
    @Test
    public void givenValidStartAndEndTime_whenCheckStartTimeAndEndTimeCalled_thenReturnTrue() {
        // Arrange
        String dateString = "2024-10-29";
        String startTimeString = "10:00";
        String endTimeString = "12:00";

        // Act
        boolean result = inputValidator.checkStartTimeAndEndTime(dateString, startTimeString, endTimeString);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenInvalidStartTime_whenCheckStartTimeAndEndTimeCalled_thenReturnFalse() {
        // Arrange
        String dateString = "2024-10-29";
        String startTimeString = "25:00"; // Invalid time
        String endTimeString = "12:00";

        // Act
        boolean result = inputValidator.checkStartTimeAndEndTime(dateString, startTimeString, endTimeString);

        // Assert
        assertFalse(result);
    }

    // Test pour la méthode checkNumberOfPeople
    @Test
    public void givenPositiveNumberOfPeopleString_whenCheckNumberOfPeopleCalled_thenReturnTrue() {
        // Arrange
        String numberOfPeopleString = "5";

        // Act
        boolean result = inputValidator.checkNumberOfPeople(numberOfPeopleString);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenNonPositiveNumberOfPeopleString_whenCheckNumberOfPeopleCalled_thenReturnFalse() {
        // Arrange
        String numberOfPeopleString = "0";

        // Act
        boolean result = inputValidator.checkNumberOfPeople(numberOfPeopleString);

        // Assert
        assertFalse(result);
    }

    // Test pour la méthode checkRoomAvaliable
    @Test
    public void givenRoomIsAvailable_whenCheckRoomAvailableCalled_thenReturnTrue() {
        // Arrange
        List<Event> events = new ArrayList<>();
        events.add(new Event(1, "Meeting", LocalDate.of(2024, 10, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "Room1", "client1@example.com", new ArrayList<Service>()));
        String[] infoReservation = {"Room1", "client1@example.com", "2024-10-29", "12:30", "13:30", "5", "20"};

        // Act
        boolean result = inputValidator.checkRoomAvaliable(events, infoReservation);

        // Assert
        assertTrue(result, "Expected the room to be available.");
    }

    @Test
    public void givenRoomIsNotAvailable_whenCheckRoomAvailableCalled_thenReturnFalse() {
        // Arrange
        List<Event> events = new ArrayList<>();
        events.add(new Event(1, "Meeting", LocalDate.of(2024, 10, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "Room1", "client1@example.com", new ArrayList<Service>()));
        String[] infoReservation = {"Room1", "client1@example.com", "2024-10-29", "11:00", "12:30", "5", "20"};

        // Act
        boolean result = inputValidator.checkRoomAvaliable(events, infoReservation);

        // Assert
        assertFalse(result, "Expected the room to be not available.");
    }

    // Test pour la méthode checkRoomCapacity
    @Test
    public void givenRoomCapacityIsSufficient_whenCheckRoomCapacityCalled_thenReturnTrue() {
        // Arrange
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("Room1", "Conference Room", 20));
        String[] infoReservation = {"Room1", "client1@example.com", "2024-10-29", "11:00", "12:30", "5", "10"}; // 10 people

        // Act
        boolean result = inputValidator.checkRoomCapacity(rooms, infoReservation);

        // Assert
        assertTrue(result, "Expected the room capacity to be sufficient.");
    }

    @Test
    public void givenRoomCapacityIsInsufficient_whenCheckRoomCapacityCalled_thenReturnFalse() {
        // Arrange
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("Room1", "Conference Room", 20));
        String[] infoReservation = {"Room1", "client1@example.com", "2024-10-29", "11:00", "12:30", "5", "25"}; // 25 people

        // Act
        boolean result = inputValidator.checkRoomCapacity(rooms, infoReservation);

        // Assert
        assertFalse(result, "Expected the room capacity to be insufficient.");
    }

    // Test pour la méthode checkTime
    @Test
    public void givenValidTimeString_whenCheckTimeCalled_thenReturnTrue() {
        // Arrange
        String validTimeString = "14:30";

        // Act
        boolean result = inputValidator.checkTime(validTimeString);

        // Assert
        assertTrue(result, "Expected valid time string to return true.");
    }

    @Test
    public void givenInvalidTimeString_whenCheckTimeCalled_thenReturnFalse() {
        // Arrange
        String invalidTimeString = "25:00"; // Invalid time

        // Act
        boolean result = inputValidator.checkTime(invalidTimeString);

        // Assert
        assertFalse(result, "Expected invalid time string to return false.");
    }

    // Test pour la méthode checkEstimatedLength
    @Test
    public void givenValidEstimatedLengthString_whenCheckEstimatedLengthCalled_thenReturnTrue() {
        // Arrange
        String validLengthString = "01:30";

        // Act
        boolean result = inputValidator.checkEstimatedLength(validLengthString);

        // Assert
        assertTrue(result, "Expected valid estimated length string to return true.");
    }

    @Test
    public void givenInvalidEstimatedLengthString_whenCheckEstimatedLengthCalled_thenReturnFalse() {
        // Arrange
        String invalidLengthString = "2:75"; // Invalid length

        // Act
        boolean result = inputValidator.checkEstimatedLength(invalidLengthString);

        // Assert
        assertFalse(result, "Expected invalid estimated length string to return false.");
    }

    @Test
    public void givenValidDateInLetter_whenCheckIsDateInLetter_thenReturnTrue() {
        // Arrange
        String dateInLetter = "Date de demain";

        // Act
        boolean result = inputValidator.isDateInLetters(dateInLetter);

        // Assert
        assertTrue(result, "Expected valid date in letter to return true.");
    }

    @Test
    public void givenInvalidStringDate_whenCheckingDate_thenReturnFalse() {
        // Arrange
        String stringDate = LocalDate.now().minusDays(2).toString();

        // Act
        boolean result = inputValidator.checkDate(stringDate);

        // Assert
        assertFalse(result, "Expected invalid date to return false.");
    }

    @Test
    public void givenTodayStringDate_whenCheckingDate_thenReturnTrue() {
        // Arrange
        String stringDate = LocalDate.now().toString();

        // Act
        boolean result = inputValidator.checkDate(stringDate);

        // Assert
        assertTrue(result, "Expected today's date to return true.");
    }

    @Test
    public void givenCorrectStartTimeAndInvalidEndTime_whenCheckingStartTimeAndEndTime_thenReturnFalse() {
        // Arrange
        String dateTime = LocalDate.now().toString();
        String startTime = "08:00";
        String endTime = "12:13";

        // Act
        boolean result = inputValidator.checkStartTimeAndEndTime(dateTime, startTime, endTime);

        // Assert
        assertFalse(result, "Expected correct start time and invalid end time to return false.");
    }

    @Test
    public void givenInvalidStartTimeAndValidEndTime_whenCheckingStartTimeAndEndTime_thenReturnFalse() {
        // Arrange
        String dateTime = LocalDate.now().toString();
        String startTime = "08:11";
        String endTime = "12:00";

        // Act
        boolean result = inputValidator.checkStartTimeAndEndTime(dateTime, startTime, endTime);

        // Assert
        assertFalse(result, "Expected invalid start time and correct end time to return false.");
    }

    @Test
    public void givenSameRoomIdOnly_whenCheckRoomAvailable_thenReturnTrue() {
        // Arrange
        List<Event> events = new ArrayList<>();
        events.add(new Event(1, "Meeting", LocalDate.of(2024, 10, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "Room1", "client1@example.com", new ArrayList<Service>()));
        String[] infoReservation = {"Room1", "client2@example.com", "2024-10-30", "14:00", "15:00"};

        // Act
        boolean result = inputValidator.checkRoomAvaliable(events, infoReservation);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenSameDateOnly_whenCheckRoomAvailable_thenReturnTrue() {
        // Arrange
        List<Event> events = new ArrayList<>();
        events.add(new Event(1, "Meeting", LocalDate.of(2024, 10, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "Room1", "client1@example.com", new ArrayList<Service>()));
        String[] infoReservation = {"Room2", "client2@example.com", "2024-10-29", "14:00", "15:00"};

        // Act
        boolean result = inputValidator.checkRoomAvaliable(events, infoReservation);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenSameTimeslotOnly_whenCheckRoomAvailable_thenReturnTrue() {
        // Arrange
        List<Event> events = new ArrayList<>();
        events.add(new Event(1, "Meeting", LocalDate.of(2024, 10, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "Room1", "client1@example.com", new ArrayList<Service>()));
        String[] infoReservation = {"Room2", "client2@example.com", "2024-10-30", "10:30", "11:00"};

        // Act
        boolean result = inputValidator.checkRoomAvaliable(events, infoReservation);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenSameRoomidAndDate_whenCheckRoomAvailable_thenReturnTrue() {
        // Arrange
        List<Event> events = new ArrayList<>();
        events.add(new Event(1, "Meeting", LocalDate.of(2024, 10, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "Room1", "client1@example.com", new ArrayList<Service>()));
        String[] infoReservation = {"Room1", "client2@example.com", "2024-10-29", "16:00", "16:30"};

        // Act
        boolean result = inputValidator.checkRoomAvaliable(events, infoReservation);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenSameRoomidAndTimeSlot_whenCheckRoomAvailable_thenReturnTrue() {
        // Arrange
        List<Event> events = new ArrayList<>();
        events.add(new Event(1, "Meeting", LocalDate.of(2024, 10, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "Room1", "client1@example.com", new ArrayList<Service>()));
        String[] infoReservation = {"Room1", "client1@example.com", "2024-10-30", "10:00", "10:30"};

        // Act
        boolean result = inputValidator.checkRoomAvaliable(events, infoReservation);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenSameDateAndRoomid_whenCheckRoomAvailable_thenReturnTrue() {
        // Arrange
        List<Event> events = new ArrayList<>();
        events.add(new Event(1, "Meeting", LocalDate.of(2024, 10, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "Room1", "client1@example.com", new ArrayList<Service>()));
        String[] infoReservation = {"Room1", "client1@example.com", "2024-10-29", "15:00", "16:30"};

        // Act
        boolean result = inputValidator.checkRoomAvaliable(events, infoReservation);

        // Assert
        assertTrue(result);
    }
}
