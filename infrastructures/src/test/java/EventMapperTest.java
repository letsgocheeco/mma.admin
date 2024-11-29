import org.helmo.mma.admin.domains.Event;
import org.helmo.mma.admin.domains.Service;
import org.helmo.mma.admin.infrastructures.EventMapper;
import org.helmo.mma.admin.infrastructures.EventDto;
import org.helmo.mma.admin.infrastructures.EventServiceDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EventMapperTest {

    private EventMapper eventMapper;

    @BeforeEach
    public void setUp() {
        // Given : Initialisation du mapper avant chaque test
        eventMapper = new EventMapper();
    }

    @Test
    public void givenEventDtos_whenMapDtoToEvent_thenReturnEvents() {
        // Arrange
        EventDto eventDto1 = new EventDto(1, "Event 1", LocalDate.of(2024, 11, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "room101", "user1001");
        EventDto eventDto2 = new EventDto(2, "Event 2", LocalDate.of(2024, 11, 30), LocalTime.of(14, 0), LocalTime.of(16, 0), "room102", "user1002");

        EventServiceDto eventServiceDto1 = new EventServiceDto(1, 1);
        EventServiceDto eventServiceDto2 = new EventServiceDto(2, 2);

        Service service1 = new Service(1, "Service 1");
        Service service2 = new Service(2, "Service 2");

        List<EventDto> eventDtos = Arrays.asList(eventDto1, eventDto2);
        List<EventServiceDto> eventServiceDtos = Arrays.asList(eventServiceDto1, eventServiceDto2);
        List<Service> existingServices = Arrays.asList(service1, service2);

        // Act
        List<Event> events = eventMapper.mapDtoToEvent(eventDtos, eventServiceDtos, existingServices);

        // Assert
        assertEquals(2, events.size(), "Le nombre d'événements mappés doit être 2.");
        Event event1 = events.getFirst();
        assertEquals(1, event1.id(), "L'ID de l'événement 1 est incorrect.");
        assertEquals("Event 1", event1.title(), "Le titre de l'événement 1 est incorrect.");
        assertEquals(LocalDate.of(2024, 11, 29), event1.date(), "La date de l'événement 1 est incorrecte.");
        assertEquals(LocalTime.of(10, 0), event1.start(), "L'heure de début de l'événement 1 est incorrecte.");
        assertEquals(LocalTime.of(12, 0), event1.end(), "L'heure de fin de l'événement 1 est incorrecte.");
        assertEquals("room101", event1.idRoom(), "L'ID de la salle de l'événement 1 est incorrect.");
        assertEquals("user1001", event1.idUser(), "L'ID de l'utilisateur de l'événement 1 est incorrect.");
        assertEquals(1, event1.services().size(), "L'événement 1 doit avoir un service associé.");

        Event event2 = events.get(1);
        assertEquals(2, event2.id(), "L'ID de l'événement 2 est incorrect.");
        assertEquals("Event 2", event2.title(), "Le titre de l'événement 2 est incorrect.");
        assertEquals(LocalDate.of(2024, 11, 30), event2.date(), "La date de l'événement 2 est incorrecte.");
        assertEquals(LocalTime.of(14, 0), event2.start(), "L'heure de début de l'événement 2 est incorrecte.");
        assertEquals(LocalTime.of(16, 0), event2.end(), "L'heure de fin de l'événement 2 est incorrecte.");
        assertEquals("room102", event2.idRoom(), "L'ID de la salle de l'événement 2 est incorrecte.");
        assertEquals("user1002", event2.idUser(), "L'ID de l'utilisateur de l'événement 2 est incorrecte.");
        assertEquals(1, event2.services().size(), "L'événement 2 doit avoir un service associé.");
    }

    @Test
    public void givenEvent_whenMapEventDto_thenReturnEventDto() {
        // Arrange
        Service service = new Service(1, "Service 1");
        Event event = new Event(1, "Event 1", LocalDate.of(2024, 11, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "room101", "user1001", Arrays.asList(service));

        // Act
        EventDto eventDto = eventMapper.mapEventDto(event);

        // Assert
        assertEquals(1, eventDto.id(), "L'ID de l'EventDto est incorrect.");
        assertEquals("Event 1", eventDto.title(), "Le titre de l'EventDto est incorrect.");
        assertEquals(LocalDate.of(2024, 11, 29), eventDto.date(), "La date de l'EventDto est incorrecte.");
        assertEquals(LocalTime.of(10, 0), eventDto.start(), "L'heure de début de l'EventDto est incorrecte.");
        assertEquals(LocalTime.of(12, 0), eventDto.end(), "L'heure de fin de l'EventDto est incorrecte.");
        assertEquals("room101", eventDto.idRoom(), "L'ID de la salle de l'EventDto est incorrect.");
        assertEquals("user1001", eventDto.idUser(), "L'ID de l'utilisateur de l'EventDto est incorrecte.");
    }

    @Test
    public void givenEvent_whenMapEventServiceDtos_thenReturnEventServiceDtos() {
        // Arrange
        Service service1 = new Service(1, "Service 1");
        Service service2 = new Service(2, "Service 2");
        Event event = new Event(1, "Event 1", LocalDate.of(2024, 11, 29), LocalTime.of(10, 0), LocalTime.of(12, 0), "room101", "user1001", Arrays.asList(service1, service2));

        // Act
        List<EventServiceDto> eventServiceDtos = eventMapper.mapEventServiceDtos(event);

        // Assert
        assertEquals(2, eventServiceDtos.size(), "Le nombre de EventServiceDto doit être 2.");

        EventServiceDto serviceDto1 = eventServiceDtos.get(0);
        assertEquals(1, serviceDto1.idReservation(), "L'ID de réservation du premier service est incorrect.");
        assertEquals(1, serviceDto1.idService(), "L'ID du service du premier service est incorrect.");

        EventServiceDto serviceDto2 = eventServiceDtos.get(1);
        assertEquals(1, serviceDto2.idReservation(), "L'ID de réservation du second service est incorrect.");
        assertEquals(2, serviceDto2.idService(), "L'ID du service du second service est incorrect.");
    }
}
