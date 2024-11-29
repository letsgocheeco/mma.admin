import org.helmo.mma.admin.domains.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EventServiceTest {

    private EventManager eventManager;

    @BeforeEach
    public void setUp() {
        eventManager = mock(EventManager.class);
    }

    @Test
    public void givenNoEvents_whenReadEventsFromCalendar_thenEventsListIsEmpty() {
        // Arrange
        when(eventManager.read()).thenReturn(List.of());

        // Act
        var eventService = new EventService(eventManager); // Implicit read at construction

        // Assert
        assertTrue(eventService.getEvents().isEmpty());
    }

    @Test
    public void givenEvents_whenReadEventsFromCalendar_thenEventsListIsPopulated() {
        // Arrange
        Event event1 = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        Event event2 = new Event(2, "Conference", LocalDate.now().plusDays(1), LocalTime.of(12, 0), LocalTime.of(13, 0), "room2", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event1, event2));

        // Act
        var eventService = new EventService(eventManager); // Implicit read at construction

        // Assert
        List<Event> events = eventService.getEvents();
        assertEquals(2, events.size());
        assertEquals(event1, events.get(0));
        assertEquals(event2, events.get(1));
    }

    @Test
    public void givenNoEvents_whenEventAtIsCalled_ReturnsFalse() {
        // Arrange
        when(eventManager.read()).thenReturn(List.of());
        var eventService = new EventService(eventManager);

        // Act
        var result = eventService.eventAt(LocalDate.now(), LocalTime.of(10, 0), "room1");

        // Assert
        assertFalse(result);
    }


    @Test
    public void givenEvent_whenEventAtIsCalledWithMatchingEvent_thenReturnsTrue() {
        // Arrange
        when(eventManager.read()).thenReturn(List.of(
                new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>())
        ));
        var eventService = new EventService(eventManager);

        // Act
        boolean result = eventService.eventAt(LocalDate.now(), LocalTime.of(10, 0), "room1");

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenEvent_whenEventAtIsCalledWithNonMatchingRoom_thenReturnsFalse() {
        // Arrange
        when(eventManager.read()).thenReturn(List.of(
                new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>())
        ));
        var eventService = new EventService(eventManager);
        // Act
        boolean result = eventService.eventAt(LocalDate.now(), LocalTime.of(9, 0), "room2");

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenEvent_whenEventAtIsCalledWithOutOfTimeSlot_thenReturnsFalse() {
        // Arrange
        when(eventManager.read()).thenReturn(List.of(
                new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>())
        ));
        var eventService = new EventService(eventManager);
        // Act
        boolean result = eventService.eventAt(LocalDate.now(), LocalTime.of(5, 0), "room2");

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenNoEvents_whenGetEventAtIsCalled_thenThrowsException() {
        // Arrange
        when(eventManager.read()).thenReturn(List.of());
        var eventService = new EventService(eventManager);

        // Act & Assert
        assertThrows(EventNotFoundException.class, () -> eventService.getEventAt(LocalDate.now(), LocalTime.of(10, 0), "room1"));
    }

    @Test
    public void givenEvent_whenGetEventAtIsCalledWithMatchingEvent_thenReturnsEvent() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);
        // Act

        Event result = null;
        try {
            result = eventService.getEventAt(LocalDate.now(), LocalTime.of(10, 0), "room1");
        } catch (EventNotFoundException ignore) {

        }

        // Assert
        assertEquals(event, result);
    }

    @Test
    public void givenEvent_whenGetEventAtIsCalledWithUnmatchingEvent_thenThrowsException() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);

        // Act & Assert
        assertThrows(EventNotFoundException.class, () -> eventService.getEventAt(LocalDate.now(), LocalTime.of(9, 0), "room1"));
    }

    @Test
    public void givenEvent_whenEventAtIsCalledWithUnmatchingEvent_thenReturnsFalse() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);
        // Act

        Event result = null;
        try {
            result = eventService.getEventAt(LocalDate.now(), LocalTime.of(9, 0), "room1");
        } catch (EventNotFoundException ignore) {

        }

        // Assert
        assertNull(result);
    }

    @Test
    public void givenEvent_whenEventAtIsCalledWithSameRoomOnly_thenReturnsFalse() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);
        // Act

        Event result = null;
        try {
            result = eventService.getEventAt(LocalDate.now().plusDays(1), LocalTime.of(9, 0), "room1");
        } catch (EventNotFoundException ignore) {

        }

        // Assert
        assertNull(result);
    }

    @Test
    public void givenEvent_whenEventAtIsCalledWithSameDateOnly_thenReturnsFalse() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);
        // Act

        Event result = null;
        try {
            result = eventService.getEventAt(LocalDate.now(), LocalTime.of(9, 0), "room2");
        } catch (EventNotFoundException ignore) {

        }

        // Assert
        assertNull(result);
    }

    @Test
    public void givenEvent_whenEventAtIsCalledWithSameTimeslotOnly_thenReturnsFalse() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);
        // Act

        Event result = null;
        try {
            result = eventService.getEventAt(LocalDate.now().plusDays(1), LocalTime.of(10, 30), "room2");
        } catch (EventNotFoundException ignore) {

        }

        // Assert
        assertNull(result);
    }

    @Test
    public void givenEvent_whenGetEventAtIsCalledWithSameRoomOnly_thenThrowsException() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);

        // Act & Assert
        assertThrows(EventNotFoundException.class, () -> eventService.getEventAt(LocalDate.now().plusDays(1), LocalTime.of(9, 0), "room1"));
    }

    @Test
    public void givenEvent_whenGetEventAtIsCalledWithSameDateOnly_thenThrowsException() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);

        // Act & Assert
        assertThrows(EventNotFoundException.class, () -> eventService.getEventAt(LocalDate.now(), LocalTime.of(9, 0), "room2"));
    }

    @Test
    public void givenEvent_whenGetEventAtIsCalledWithSameTimeslotOnly_thenThrowsException() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);

        // Act & Assert
        assertThrows(EventNotFoundException.class, () -> eventService.getEventAt(LocalDate.now().plusDays(1), LocalTime.of(10, 30), "room2"));
    }

    @Test
    public void givenEvent_whenEventAtIsCalledWithOutOfTimeslot_thenThrowsException() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);

        // Act & Assert
        assertThrows(EventNotFoundException.class, () -> eventService.getEventAt(LocalDate.now(), LocalTime.of(5, 30), "room1"));
    }

    @Test
    public void givenEvent_whenEventAtIsCalledWithNonMatchingRoom_thenThrowsException() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(List.of(event));
        var eventService = new EventService(eventManager);

        // Act & Assert
        assertThrows(EventNotFoundException.class, () -> eventService.getEventAt(LocalDate.now(), LocalTime.of(10, 30), "room2"));
    }


    @Test
    public void whenAddEvent_thenEventIsAdded() {
        // Arrange
        var event = new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>());
        when(eventManager.read()).thenReturn(new ArrayList<>());
        doNothing().when(eventManager).write(event);
        var eventService = new EventService(eventManager);

        // Act
        eventService.addEvent(event);

        // Assert
        assertFalse(eventService.getEvents().isEmpty());
        assertTrue(eventService.getEvents().contains(event));
    }

    @Test
    public void WhenMaxIdIsCalled_thenReturnMaxId() {
        // Arrange
        when(eventManager.read()).thenReturn(new ArrayList<>(List.of(
                new Event(1, "Meeting", LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0), "room1", "client@example.com", new ArrayList<Service>()),
                new Event(2, "Conference", LocalDate.now().plusDays(1), LocalTime.of(12, 0), LocalTime.of(13, 0), "room2", "client@example.com", new ArrayList<Service>())
        )));

        // Act
        var eventService = new EventService(eventManager);
        int maxId = eventService.getMaxId();

        // Assert
        assertEquals(2, maxId);
    }
}
