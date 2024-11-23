//import org.helmo.mma.admin.domains.InputValidator;
//import org.helmo.mma.admin.domains.Event;
//import org.helmo.mma.admin.domains.Room;
//import org.helmo.mma.admin.domains.User;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class InputCheckerTest {
//
//    // Test pour la méthode checkRoomId
//    @Test
//    void givenExistingRoomId_whenCheckRoomIdCalled_thenReturnTrue() {
//        // Arrange
//        List<Room> rooms = new ArrayList<>();
//        rooms.add(new Room("Room1", "Conference Room", 20));
//        String roomId = "Room1";
//
//        // Act
//        boolean result = InputValidator.checkRoomId(rooms, roomId);
//
//        // Assert
//        assertTrue(result, "Expected to find the existing room ID.");
//    }
//
//    @Test
//    void givenNonExistingRoomId_whenCheckRoomIdCalled_thenReturnFalse() {
//        // Arrange
//        List<Room> rooms = new ArrayList<>();
//        rooms.add(new Room("Room1", "Conference Room", 20));
//        String roomId = "Room2";
//
//        // Act
//        boolean result = InputValidator.checkRoomId(rooms, roomId);
//
//        // Assert
//        assertFalse(result, "Expected not to find the non-existing room ID.");
//    }
//
//    // Test pour la méthode checkClientId
//    @Test
//    void givenExistingClientId_whenCheckClientIdCalled_thenReturnTrue() {
//        // Arrange
//        List<User> users = new ArrayList<>();
//        users.add(new User("User1", "John", "Doe", "john.doe@example.com"));
//        String userId = "User1";
//
//        // Act
//        boolean result = InputValidator.checkClientId(users, userId);
//
//        // Assert
//        assertTrue(result, "Expected to find the existing client ID.");
//    }
//
//    @Test
//    void givenNonExistingClientId_whenCheckClientIdCalled_thenReturnFalse() {
//        // Arrange
//        List<User> users = new ArrayList<>();
//        users.add(new User("User1", "John", "Doe", "john.doe@example.com"));
//        String userId = "User2";
//
//        // Act
//        boolean result = InputValidator.checkClientId(users, userId);
//
//        // Assert
//        assertFalse(result, "Expected not to find the non-existing client ID.");
//    }
//
//    // Test pour la méthode checkDate
//    @Test
//    void givenValidDateString_whenCheckDateCalled_thenReturnTrue() {
//        // Arrange
//        String validDateString = "2024-10-29";
//
//        // Act
//        boolean result = InputValidator.checkDate(validDateString);
//
//        // Assert
//        assertTrue(result, "Expected valid date string to return true.");
//    }
//
//    @Test
//    void givenInvalidDateString_whenCheckDateCalled_thenReturnFalse() {
//        // Arrange
//        String invalidDateString = "20244-02-30"; // Invalid date
//
//        // Act
//        boolean result = InputValidator.checkDate(invalidDateString);
//
//        // Assert
//        assertFalse(result, "Expected invalid date string to return false.");
//    }
//
//    @Test
//    void givenDateInLetters_whenCheckDateCalled_thenReturnTrue() {
//        // Arrange
//        String dateString = "date de demain";
//
//        // Act
//        boolean result = InputValidator.checkDate(dateString);
//
//        // Assert
//        assertTrue(result, "Expected date in letters to return true.");
//    }
//
//    // Test pour la méthode checkStartTimeAndEndTime
//    @Test
//    void givenValidStartAndEndTime_whenCheckStartTimeAndEndTimeCalled_thenReturnTrue() {
//        // Arrange
//        String dateString = "2024-10-29";
//        String startTimeString = "10:00";
//        String endTimeString = "12:00";
//
//        // Act
//        boolean result = InputValidator.checkStartTimeAndEndTime(dateString, startTimeString, endTimeString);
//
//        // Assert
//        assertTrue(result, "Expected valid start and end times to return true.");
//    }
//
//    @Test
//    void givenInvalidStartTime_whenCheckStartTimeAndEndTimeCalled_thenReturnFalse() {
//        // Arrange
//        String dateString = "2024-10-29";
//        String startTimeString = "25:00"; // Invalid time
//        String endTimeString = "12:00";
//
//        // Act
//        boolean result = InputValidator.checkStartTimeAndEndTime(dateString, startTimeString, endTimeString);
//
//        // Assert
//        assertFalse(result, "Expected invalid start time to return false.");
//    }
//
//    // Test pour la méthode checkNumberOfPeople
//    @Test
//    void givenPositiveNumberOfPeopleString_whenCheckNumberOfPeopleCalled_thenReturnTrue() {
//        // Arrange
//        String numberOfPeopleString = "5";
//
//        // Act
//        boolean result = InputValidator.checkNumberOfPeople(numberOfPeopleString);
//
//        // Assert
//        assertTrue(result, "Expected positive number of people string to return true.");
//    }
//
//    @Test
//    void givenNonPositiveNumberOfPeopleString_whenCheckNumberOfPeopleCalled_thenReturnFalse() {
//        // Arrange
//        String numberOfPeopleString = "0";
//
//        // Act
//        boolean result = InputValidator.checkNumberOfPeople(numberOfPeopleString);
//
//        // Assert
//        assertFalse(result, "Expected non-positive number of people string to return false.");
//    }
//
//    // Test pour la méthode checkRoomAvaliable
//    @Test
//    void givenRoomIsAvailable_whenCheckRoomAvailableCalled_thenReturnTrue() {
//        // Arrange
//        List<Event> events = new ArrayList<>();
//        events.add(new Event("Meeting", LocalDate.of(2024, 10, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "Room1", "client1@example.com"));
//        String[] infoReservation = {"Room1", "client1@example.com", "2024-10-29", "12:30", "13:30", "5", "20"};
//
//        // Act
//        boolean result = InputValidator.checkRoomAvaliable(events, infoReservation);
//
//        // Assert
//        assertTrue(result, "Expected the room to be available.");
//    }
//
//    @Test
//    void givenRoomIsNotAvailable_whenCheckRoomAvailableCalled_thenReturnFalse() {
//        // Arrange
//        List<Event> events = new ArrayList<>();
//        events.add(new Event("Meeting", LocalDate.of(2024, 10, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "Room1", "client1@example.com"));
//        String[] infoReservation = {"Room1", "client1@example.com", "2024-10-29", "11:00", "12:30", "5", "20"};
//
//        // Act
//        boolean result = InputValidator.checkRoomAvaliable(events, infoReservation);
//
//        // Assert
//        assertFalse(result, "Expected the room to be not available.");
//    }
//
//    // Test pour la méthode checkRoomCapacity
//    @Test
//    void givenRoomCapacityIsSufficient_whenCheckRoomCapacityCalled_thenReturnTrue() {
//        // Arrange
//        List<Room> rooms = new ArrayList<>();
//        rooms.add(new Room("Room1", "Conference Room", 20));
//        String[] infoReservation = {"Room1", "client1@example.com", "2024-10-29", "11:00", "12:30", "5", "10"}; // 10 people
//
//        // Act
//        boolean result = InputValidator.checkRoomCapacity(rooms, infoReservation);
//
//        // Assert
//        assertTrue(result, "Expected the room capacity to be sufficient.");
//    }
//
//    @Test
//    void givenRoomCapacityIsInsufficient_whenCheckRoomCapacityCalled_thenReturnFalse() {
//        // Arrange
//        List<Room> rooms = new ArrayList<>();
//        rooms.add(new Room("Room1", "Conference Room", 20));
//        String[] infoReservation = {"Room1", "client1@example.com", "2024-10-29", "11:00", "12:30", "5", "25"}; // 25 people
//
//        // Act
//        boolean result = InputValidator.checkRoomCapacity(rooms, infoReservation);
//
//        // Assert
//        assertFalse(result, "Expected the room capacity to be insufficient.");
//    }
//
//    // Test pour la méthode checkTime
//    @Test
//    void givenValidTimeString_whenCheckTimeCalled_thenReturnTrue() {
//        // Arrange
//        String validTimeString = "14:30";
//
//        // Act
//        boolean result = InputValidator.checkTime(validTimeString);
//
//        // Assert
//        assertTrue(result, "Expected valid time string to return true.");
//    }
//
//    @Test
//    void givenInvalidTimeString_whenCheckTimeCalled_thenReturnFalse() {
//        // Arrange
//        String invalidTimeString = "25:00"; // Invalid time
//
//        // Act
//        boolean result = InputValidator.checkTime(invalidTimeString);
//
//        // Assert
//        assertFalse(result, "Expected invalid time string to return false.");
//    }
//
//    // Test pour la méthode checkEstimatedLength
//    @Test
//    void givenValidEstimatedLengthString_whenCheckEstimatedLengthCalled_thenReturnTrue() {
//        // Arrange
//        String validLengthString = "01:30";
//
//        // Act
//        boolean result = InputValidator.checkEstimatedLength(validLengthString);
//
//        // Assert
//        assertTrue(result, "Expected valid estimated length string to return true.");
//    }
//
//    @Test
//    void givenInvalidEstimatedLengthString_whenCheckEstimatedLengthCalled_thenReturnFalse() {
//        // Arrange
//        String invalidLengthString = "2:75"; // Invalid length
//
//        // Act
//        boolean result = InputValidator.checkEstimatedLength(invalidLengthString);
//
//        // Assert
//        assertFalse(result, "Expected invalid estimated length string to return false.");
//    }
//
//    @Test
//    void givenValidDateInLetter_whenCheckIsDateInLetter_thenReturnTrue() {
//        // Arrange
//        String dateInLetter = "Date de demain";
//
//        // Act
//        boolean result = InputValidator.isDateInLetters(dateInLetter);
//
//        // Assert
//        assertTrue(result, "Expected valid date in letter to return true.");
//    }
//
//    @Test
//    void givenValidDateInLetter_whenParsingDate_thenReturnCorrectDate() {
//        // Arrange
//        String dateStringTomorrow = "Date de demain";
//        String dateStringAfterTomorrow = "Date d'apres-demain";
//
//        // Act
//        LocalDate dateTomorrow = InputValidator.parseDate(dateStringTomorrow);
//        LocalDate dateAfterTomorrow = InputValidator.parseDate(dateStringAfterTomorrow);
//
//        // Assert
//        assertEquals(LocalDate.now().plusDays(1), dateTomorrow);
//        assertEquals(LocalDate.now().plusDays(2), dateAfterTomorrow);
//    }
//
//    @Test
//    void givenValidDate_whenParsingDate_thenReturnCorrectDate() {
//        // Arrange
//        String dateString = LocalDate.now().plusDays(1).toString();
//
//        // Act
//        LocalDate date = InputValidator.parseDate(dateString);
//
//        // Assert
//        assertEquals(LocalDate.now().plusDays(1), date);
//    }
//
//    @Test
//    void givenInvalidStringDate_whenCheckingDate_thenReturnFalse() {
//        // Arrange
//        String stringDate = LocalDate.now().minusDays(2).toString();
//
//        // Act
//        boolean result = InputValidator.checkDate(stringDate);
//
//        // Assert
//        assertFalse(result, "Expected invalid date to return false.");
//    }
//
//    @Test
//    void givenTodayStringDate_whenCheckingDate_thenReturnTrue() {
//        // Arrange
//        String stringDate = LocalDate.now().toString();
//
//        // Act
//        boolean result = InputValidator.checkDate(stringDate);
//
//        // Assert
//        assertTrue(result, "Expected today's date to return true.");
//    }
//
//    @Test
//    void givenCorrectStartTimeAndInvalidEndTime_whenCheckingStartTimeAndEndTime_thenReturnFalse() {
//        // Arrange
//        String dateTime = LocalDate.now().toString();
//        String startTime = "08:00";
//        String endTime = "12:13";
//
//        // Act
//        boolean result = InputValidator.checkStartTimeAndEndTime(dateTime, startTime, endTime);
//
//        // Assert
//        assertFalse(result, "Expected correct start time and invalid end time to return false.");
//    }
//
//    @Test
//    void givenInvalidStartTimeAndValidEndTime_whenCheckingStartTimeAndEndTime_thenReturnFalse() {
//        // Arrange
//        String dateTime = LocalDate.now().toString();
//        String startTime = "08:11";
//        String endTime = "12:00";
//
//        // Act
//        boolean result = InputValidator.checkStartTimeAndEndTime(dateTime, startTime, endTime);
//
//        // Assert
//        assertFalse(result, "Expected invalid start time and correct end time to return false.");
//    }
//
//}
