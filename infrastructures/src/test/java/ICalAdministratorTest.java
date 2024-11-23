//import org.helmo.mma.admin.domains.Event;
//import org.junit.jupiter.api.*;
//
//import java.time.*;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class ICalAdministratorTest {
//
//    private ICalAdministrator calAdmin;
//
//    @BeforeEach
//    public void setUp() {
//        // Initialize ICalAdministrator with path to test ICS file in resources
//        String calPath = "src/test/resources/test_calendar.ics";
//        calAdmin = new ICalAdministrator(calPath);
//        // Ensure the calendar file is created and has default content
//        calAdmin.writeCalendarIfNotExists();
//    }
//
//    @Test
//    public void givenEmptyCalendar_whenWritingEventAndReading_thenReturnCorrectEvent() {
//        // Arrange
//        calAdmin.writeFile(List.of()); // Writes empty file
//
//        // Act
//        Event event = new Event("Meeting", LocalDate.of(2024, 10, 26), LocalTime.of(10, 0), LocalTime.of(11, 0), "Room1", "john.doe@example.com");
//        calAdmin.writeFile(List.of(event));
//        List<Event> events = calAdmin.readFile();
//
//        // Assert
//        assertEquals(1, events.size(), "There should be one event in the calendar.");
//        assertEquals("Meeting", events.get(0).title(), "The event title should match.");
//        assertEquals("Room1", events.get(0).idRoom(), "The room ID should match.");
//        assertEquals("john.doe@example.com", events.get(0).clientEmail(), "The organizer email should match.");
//    }
//
//    @Test
//    public void givenMultipleEvents_whenWritingAndReading_thenReturnCorrectEvents() {
//        // Arrange
//        calAdmin.writeFile(List.of()); // Writes empty file
//
//        // Act
//        Event event1 = new Event("Workshop", LocalDate.of(2024, 10, 26), LocalTime.of(9, 0), LocalTime.of(12, 0), "Room1", "jane.doe@example.com");
//        Event event2 = new Event("Conference", LocalDate.of(2024, 10, 27), LocalTime.of(14, 0), LocalTime.of(15, 30), "Room2", "john.doe@example.com");
//        calAdmin.writeFile(List.of(event1, event2));
//        List<Event> events = calAdmin.readFile();
//
//        // Assert
//        assertEquals(2, events.size(), "There should be two events in the calendar.");
//        assertEquals("Workshop", events.get(0).title(), "The first event title should match.");
//        assertEquals("Conference", events.get(1).title(), "The second event title should match.");
//    }
//
//    @Test
//    public void givenEvents_whenWritingEmptyFile_thenOverwritesEventsAndWritesEmptyFile() {
//        // Arrange
//        Event event1 = new Event("Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "Room1", "john.doe@example.com");
//        calAdmin.writeFile(List.of(event1)); // Write initial event
//
//        // Act
//        calAdmin.writeFile(List.of()); // Writes empty file
//        List<Event> events = calAdmin.readFile();
//
//        // Assert
//        assertTrue(events.isEmpty(), "The event list should be empty after overwriting.");
//    }
//
//    @Test
//    public void givenInvalidPath_whenWritingFile_thenCatchIOException() {
//        // Arrange
//        String invalidPath = "src/test/resources/invalid_directory/test_calendar.ics";
//        ICalAdministrator invalidCalAdmin = new ICalAdministrator(invalidPath);
//        Event event = new Event("Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "Room1", "john.doe@example.com");
//
//        // Act and assert
//        assertDoesNotThrow(() -> invalidCalAdmin.writeFile(List.of(event)), "The writeFile method should handle permission exceptions gracefully.");
//    }
//
//    @Test
//    public void givenInvalidPath_whenReadingFile_thenCatchIOException() {
//        // Arrange
//        String invalidPath = "src/test/resources/invalid_directory/test_calendar.ics";
//        ICalAdministrator invalidCalAdmin = new ICalAdministrator(invalidPath);
//
//        // Act and assert
//        assertDoesNotThrow(() -> invalidCalAdmin.readFile(), "The writeFile method should handle permission exceptions gracefully.");
//    }
//
//    @Test
//    public void givenEmptyEventCalendar_whenReadingFile_thenReturnEmptyList() {
//        // Arrange
//        ICalAdministrator icalAdmin = new ICalAdministrator("src/test/resources/fake_empty_event_calendar.ics");
//
//        // Act
//        List<Event> events = icalAdmin.readFile();
//
//        // Assert
//        assertTrue(events.isEmpty(), "There should be no events in the calendar.");
//    }
//
//    @Test
//    public void givenEmptyCalendar_whenReadingFile_thenReturnEmptyList() {
//        // Arrange
//        ICalAdministrator icalAdmin = new ICalAdministrator("src/test/resources/fake_empty_calendar.ics");
//
//        // Act
//        List<Event> events = icalAdmin.readFile();
//
//        // Assert
//        assertTrue(events.isEmpty(), "There should be no events in the calendar.");
//    }
//}
