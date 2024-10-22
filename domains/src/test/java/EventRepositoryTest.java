import org.helmo.mma.admin.domains.CalendarAdministrator;
import org.helmo.mma.admin.domains.Event;
import org.helmo.mma.admin.domains.EventRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EventRepositoryTest {

    private EventRepository eventRepository;
    private CalendarAdministrator calendarAdministratorMock;
    private Event eventMock;

    @BeforeEach
    void setUp() {
        calendarAdministratorMock = Mockito.mock(CalendarAdministrator.class);
        eventMock = Mockito.mock(Event.class);
        eventRepository = new EventRepository(calendarAdministratorMock);
    }

    @Test
    void testReadEventsFromCalendar() {
        // Préparation : simulons la lecture des événements à partir du calendrier
        List<Event> eventList = new ArrayList<>();
        eventList.add(eventMock);
        Mockito.when(calendarAdministratorMock.readFile()).thenReturn(eventList);

        // Action : appeler la méthode readEventsFromCalendar()
        eventRepository.readEventsFromCalendar();

        // Vérification : vérifier que les événements ont bien été lus et assignés
        List<Event> events = eventRepository.getEvents();
        assertEquals(1, events.size());
        assertEquals(eventMock, events.get(0));
    }

    @Test
    void testWriteCalendarIfNotExists() {
        // Action : appeler la méthode writeCalendarIfNotExists()
        eventRepository.writeCalendarIfNotExists();

        // Vérification : s'assurer que la méthode du mock a été appelée
        Mockito.verify(calendarAdministratorMock).writeCalendarIfNotExists();
    }

    @Test
    void testAddEvent() {
        // Action : appeler addEvent()
        // eventRepository.addEvent(eventMock); FIXME NEW addEvent Method

        // Vérification : s'assurer que l'événement est ajouté et que l'écriture est faite
        assertTrue(eventRepository.getEvents().contains(eventMock));
        Mockito.verify(calendarAdministratorMock, Mockito.times(2)).writeFile(Mockito.anyList());
    }

    @Test
    void testEventAt_TrueWhenEventExists() {
        // Préparation : un événement est déjà planifié
        LocalDate date = LocalDate.of(2024, 10, 19);
        LocalTime start = LocalTime.of(10, 0);
        LocalTime end = LocalTime.of(12, 0);
        String roomId = "room1";

        // Simuler les méthodes de l'eventMock
        Mockito.when(eventMock.date()).thenReturn(date);
        Mockito.when(eventMock.start()).thenReturn(start);
        Mockito.when(eventMock.end()).thenReturn(end);
        Mockito.when(eventMock.idRoom()).thenReturn(roomId);

        // Ajouter l'événement à la liste des événements
        // eventRepository.addEvent(eventMock); FIXME NEW addEvent Method

        // Action : vérifier si un événement existe pour une date et un créneau horaire donnés
        boolean result = eventRepository.eventAt(date, LocalTime.of(11, 0), roomId);

        // Vérification : il doit retourner true
        assertTrue(result);
    }

    @Test
    void testEventAt_FalseWhenNoEvent() {
        // Préparation : pas d'événement planifié
        LocalDate date = LocalDate.of(2024, 10, 19);
        LocalTime timeSlot = LocalTime.of(10, 0);
        String roomId = "room1";

        // Action : vérifier qu'aucun événement n'est présent
        boolean result = eventRepository.eventAt(date, timeSlot, roomId);

        // Vérification : il doit retourner false
        assertFalse(result);
    }
}

