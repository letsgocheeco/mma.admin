import org.helmo.mma.admin.domains.Event;
import org.helmo.mma.admin.infrastructures.ICalAdministrator;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ICalAdministratorTest {

    private ICalAdministrator icalAdmin;
    private Path tempIcsFile;

    @BeforeEach
    public void setUp() throws IOException {
        // Create a temporary file for the .ics data
        tempIcsFile = Files.createTempFile("test_calendar", ".ics");

        // Create a list of events
        List<Event> events = new ArrayList<>();
        events.add(new Event("0", "Meeting with team", LocalDate.of(2024, 10, 20),
                LocalTime.of(10, 0), LocalTime.of(11, 0), "Room1", "Alice@gmail.com"));
        events.add(new Event("1", "Project presentation", LocalDate.of(2024, 10, 21),
                LocalTime.of(14, 0), LocalTime.of(15, 0), "Room2", "Bob@gmail.com"));

        // Write these events to the temporary .ics file
        icalAdmin = new ICalAdministrator(tempIcsFile.toString());
        icalAdmin.writeFile(events);
    }

    @AfterEach
    public void tearDown() throws IOException {
        // Delete the temporary file after tests
        Files.deleteIfExists(tempIcsFile);
    }

    @Test
    public void testReadFileWithMultipleEvents() {
        // Act
        List<Event> events = icalAdmin.readFile();

        // Assert
        assertNotNull(events);
        assertEquals(2, events.size()); // Ensure two events are read
    }

    @Test
    public void testReadEmptyFile() throws IOException {
        // Prepare: Create an empty .ics file
        Files.writeString(tempIcsFile, "BEGIN:VCALENDAR\nEND:VCALENDAR");

        // Act
        List<Event> events = icalAdmin.readFile();

        // Assert
        assertNotNull(events);
        assertEquals(0, events.size()); // Ensure no events are read
    }

    @Test
    public void testWriteAndReadFile() {
        // Prepare a new event
        Event newEvent = new Event("2", "Lunch with Client", LocalDate.of(2024, 10, 22),
                LocalTime.of(12, 0), LocalTime.of(13, 0), "Room3", "Charlie@gmail.com");

        // Act: Write a new event to the file
        icalAdmin.writeFile(List.of(newEvent));

        // Read the events from the file
        List<Event> events = icalAdmin.readFile();

        // Assert
        assertNotNull(events);
        assertEquals(1, events.size()); // Ensure one event is read
        assertEquals(newEvent, events.getFirst()); // Ensure the event matches the written one
    }
}
