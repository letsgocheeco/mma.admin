//import org.helmo.mma.admin.domains.Event;
//import org.helmo.mma.admin.domains.EventService;
//import org.helmo.mma.admin.domains.Slot;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//public class EventRepositoryTest {
//
//    private EventService eventRepository;
//    private CalendarAdministrator calendarAdministrator;
//
//    @BeforeEach
//    public void setUp() {
//        calendarAdministrator = mock(CalendarAdministrator.class);
//        eventRepository = new EventService(calendarAdministrator);
//    }
//
//    @Test
//    public void givenNoEvents_whenReadEventsFromCalendar_thenEventsListIsEmpty() {
//        // Arrange
//        when(calendarAdministrator.readFile()).thenReturn(List.of());
//
//        // Act
//        eventRepository.readEventsFromCalendar();
//
//        // Assert
//        assertTrue(eventRepository.getEvents().isEmpty(), "Events list should be empty.");
//    }
//
//    @Test
//    public void givenEvents_whenReadEventsFromCalendar_thenEventsListIsPopulated() {
//        // Arrange
//        Event event1 = new Event("Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com");
//        Event event2 = new Event("Conference", LocalDate.now().plusDays(1), LocalTime.of(12, 0), LocalTime.of(13, 0), "room2", "client@example.com");
//        when(calendarAdministrator.readFile()).thenReturn(List.of(event1, event2));
//
//        // Act
//        eventRepository.readEventsFromCalendar();
//
//        // Assert
//        List<Event> events = eventRepository.getEvents();
//        assertEquals(2, events.size(), "Events list should contain two events.");
//        assertEquals(event1, events.get(0), "First event should be the meeting.");
//        assertEquals(event2, events.get(1), "Second event should be the conference.");
//    }
//
//    @Test
//    public void whenWriteCalendarIfNotExists_thenCalendarAdministratorCalled() {
//        // Act
//        eventRepository.writeCalendarIfNotExists();
//
//        // Assert
//        verify(calendarAdministrator).writeCalendarIfNotExists();
//    }
//
//    @Test
//    public void givenNoEvents_whenEventAtIsCalled_thenReturnsFalse() {
//        // Act
//        boolean result = eventRepository.eventAt(LocalDate.now(), LocalTime.of(10, 0), "room1");
//
//        // Assert
//        assertFalse(result, "Should return false as there are no events.");
//    }
//
//    @Test
//    public void givenEvent_whenEventAtIsCalledWithMatchingEvent_thenReturnsTrue() {
//        // Arrange
//        Event event = new Event("Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com");
//        var slot = new Slot(event.start(), event.end());
//        eventRepository.addEvent(event.title(), event.date(), slot, event.idRoom(), event.clientEmail());
//
//        // Act
//        boolean result = eventRepository.eventAt(LocalDate.now(), LocalTime.of(10, 0), "room1");
//
//        // Assert
//        assertTrue(result, "Should return true as the event is at the specified date and time.");
//    }
//
//    @Test
//    public void givenEvent_whenEventAtIsCalledWithNonMatchingRoom_thenReturnsFalse() {
//        // Arrange
//        Event event = new Event("Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com");
//        var slot = new Slot(event.start(), event.end());
//        eventRepository.addEvent(event.title(), event.date(), slot, event.idRoom(), event.clientEmail());
//
//        // Act
//        boolean result = eventRepository.eventAt(LocalDate.now(), LocalTime.of(10, 0), "room2");
//
//        // Assert
//        assertFalse(result, "Should return false as the event is in room1, not room2.");
//    }
//
//    @Test
//    public void givenEvent_whenEventAtIsCalledWithOutOfTimeSlot_thenReturnsFalse() {
//        // Arrange
//        Event event = new Event("Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com");
//        var slot = new Slot(event.start(), event.end());
//        eventRepository.addEvent(event.title(), event.date(), slot, event.idRoom(), event.clientEmail());
//
//        // Act
//        boolean result = eventRepository.eventAt(LocalDate.now(), LocalTime.of(11, 1), "room1");
//
//        // Assert
//        assertFalse(result, "Should return false as the time slot is outside the event duration.");
//    }
//
//    @Test
//    public void givenNoEvents_whenGetEventAtIsCalled_thenReturnsNull() {
//        // Act
//        Event result = eventRepository.getEventAt(LocalDate.now(), LocalTime.of(10, 0), "room1");
//
//        // Assert
//        assertNull(result, "Should return null as there are no events.");
//    }
//
//    @Test
//    public void givenEvent_whenGetEventAtIsCalledWithMatchingEvent_thenReturnsEvent() {
//        // Arrange
//        Event event = new Event("Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com");
//        var slot = new Slot(event.start(), event.end());
//        eventRepository.addEvent(event.title(), event.date(), slot, event.idRoom(), event.clientEmail());
//
//        // Act
//        Event result = eventRepository.getEventAt(LocalDate.now(), LocalTime.of(10, 0), "room1");
//
//        // Assert
//        assertEquals(event, result, "Should return the event that matches the date, time, and room.");
//    }
//
//    @Test
//    public void givenEvent_whenGetEventAtIsCalledWithNonMatchingRoom_thenReturnsNull() {
//        // Arrange
//        Event event = new Event("Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com");
//        var slot = new Slot(event.start(), event.end());
//        eventRepository.addEvent(event.title(), event.date(), slot, event.idRoom(), event.clientEmail());
//
//        // Act
//        Event result = eventRepository.getEventAt(LocalDate.now(), LocalTime.of(10, 0), "room2");
//
//        // Assert
//        assertNull(result, "Should return null as the event is in room1, not room2.");
//    }
//
//    @Test
//    public void givenEvent_whenGetEventAtIsCalledWithOutOfTimeSlot_thenReturnsNull() {
//        // Arrange
//        Event event = new Event("Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com");
//        var slot = new Slot(event.start(), event.end());
//        eventRepository.addEvent(event.title(), event.date(), slot, event.idRoom(), event.clientEmail());
//
//        // Act
//        Event result = eventRepository.getEventAt(LocalDate.now(), LocalTime.of(11, 1), "room1");
//
//        // Assert
//        assertNull(result, "Should return null as the time slot is outside the event duration.");
//    }
//
//    @Test
//    public void whenAddEvent_thenEventIsAddedAndWrittenToCalendar() {
//        // Arrange
//        String title = "Meeting";
//        LocalDate date = LocalDate.now();
//        LocalTime start = LocalTime.of(10, 0);
//        LocalTime end = LocalTime.of(11, 0);
//        String roomId = "room1";
//        String clientEmail = "client@example.com";
//        var slot = new Slot(start, end);
//        // Act
//        eventRepository.addEvent(title, date, slot, roomId, clientEmail);
//
//        // Assert
//        List<Event> events = eventRepository.getEvents();
//        assertEquals(1, events.size(), "There should be one event added.");
//        assertEquals(title, events.get(0).title(), "The event title should match the added title.");
//        verify(calendarAdministrator).writeFile(events);
//    }
//}
