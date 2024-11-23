//import org.helmo.mma.admin.domains.*;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.Duration;
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.Arrays;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.when;
//
//public class RoomReservationCalculatorTest {
//
//    private RoomReservationCalculator calculator;
//    private EventService mockEventRepository;
//    private RoomService mockRoomRepository;
//
//    @BeforeEach
//    public void setUp() {
//        mockEventRepository = mock(EventService.class);
//        mockRoomRepository = mock(RoomService.class);
//        calculator = new RoomReservationCalculator(mockEventRepository, mockRoomRepository);
//    }
//
//    @Test
//    public void givenTwoRoomsWithDifferentCapacity_whenProposeRoomReservations_thenReturnExactCapacityFirst() {
//        // Arrange
//        Room room1 = new Room("room1", "Room 1", 10); // Exact capacity for 10 people
//        Room room2 = new Room("room2", "Room 2", 20); // Larger capacity
//        List<Room> rooms = Arrays.asList(room1, room2);
//        List<Event> events = List.of();
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//
//        LocalDate date = LocalDate.now();
//        Duration duration = Duration.ofMinutes(30);
//        int numberOfPeople = 10;
//
//        // Act
//        List<RoomProposal> proposals = calculator.proposeRoomReservations(date, duration, numberOfPeople);
//
//        // Assert
//        assertEquals(room1, proposals.getFirst().room(), "Room 1 should be the first proposal due to its capacity");
//    }
//
//    @Test
//    public void givenTwoRoomsWithDifferentCapacityAndExactFit_whenProposeRoomReservations_thenBestFitFirst() {
//        // Arrange
//        Room room1 = new Room("room1", "Room 1", 10); // Exact capacity for 10 people
//        Room room2 = new Room("room2", "Room 2", 15); // Over capacity
//        List<Room> rooms = Arrays.asList(room1, room2);
//        List<Event> events = List.of();
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//
//        LocalDate date = LocalDate.now();
//        Duration duration = Duration.ofMinutes(30);
//        int numberOfPeople = 10;
//
//        // Act
//        List<RoomProposal> proposals = calculator.proposeRoomReservations(date, duration, numberOfPeople);
//
//        // Assert
//        assertEquals(room1, proposals.getFirst().room(), "Room 1 should be the first proposal due to exact fit capacity.");
//    }
//
//    @Test
//    public void givenValidReservation_whenProposeRoomReservations_thenClosestDateFirst() {
//        // Arrange
//        Room room1 = new Room("room1", "Room 1", 10);
//        Room room2 = new Room("room2", "Room 2", 10);
//        List<Room> rooms = Arrays.asList(room1, room2);
//        List<Event> events = List.of();
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//
//        LocalDate today = LocalDate.now();
//        LocalDate tomorrow = today.plusDays(1);
//        Duration duration = Duration.ofMinutes(30);
//        int numberOfPeople = 10;
//
//        // Act
//        List<RoomProposal> proposalsToday = calculator.proposeRoomReservations(today, duration, numberOfPeople);
//        List<RoomProposal> proposalsTomorrow = calculator.proposeRoomReservations(tomorrow, duration, numberOfPeople);
//
//        // Assert
//        assertEquals(LocalDate.now(), proposalsToday.getFirst().date(), "Today's suggestion should match day");
//        assertEquals(LocalDate.now().plusDays(1), proposalsTomorrow.getFirst().date(), "Tomorrow's suggestion should match day");
//    }
//
//    @Test
//    public void givenEventsOccupyingRooms_whenProposeRoomReservations_thenOnlyAvailableRoomsReturned() {
//        // Arrange
//        Room room1 = new Room("room1", "Room 1", 10);
//        Room room2 = new Room("room2", "Room 2", 20);
//        Room room3 = new Room("room3", "Room 3", 5); // Under capacity
//        List<Room> rooms = Arrays.asList(room1, room2, room3);
//        // Event occupying room1
//        Event event1 = new Event("Event 1", LocalDate.now(), LocalTime.of(8, 0), LocalTime.of(17, 0), room1.id(), "client@example.com");
//        Event event2 = new Event("Event 2", LocalDate.now().plusDays(1), LocalTime.of(8, 0), LocalTime.of(17, 0), room1.id(), "client@example.com");
//        Event event3 = new Event("Event 3", LocalDate.now().plusDays(2), LocalTime.of(8, 0), LocalTime.of(17, 0), room1.id(), "client@example.com");
//        List<Event> events = List.of(event1, event2, event3);
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//
//
//        LocalDate date = LocalDate.now();
//        Duration duration = Duration.ofMinutes(30);
//        int numberOfPeople = 10;
//
//        // Act
//        List<RoomProposal> proposals = calculator.proposeRoomReservations(date, duration, numberOfPeople);
//
//        // Assert
//        assertEquals(3, proposals.size(), "There should be exactly 3 available proposals, 1 for each day in room 2");
//        for (int i = 0; i < 3; i++) {
//            assertEquals(room2, proposals.get(i).room(), "Room 2 should be the only room available");
//        }
//    }
//
//    @Test
//    public void givenNoAvailableRooms_whenProposeRoomReservations_thenReturnEmptyList() {
//        // Arrange
//        Room room1 = new Room("room1", "Room 1", 10);
//        Room room2 = new Room("room2", "Room 2", 20);
//        List<Room> rooms = Arrays.asList(room1, room2);
//        // Event occupying both rooms
//        Event event1 = new Event("Event 1", LocalDate.now(), LocalTime.of(8, 0), LocalTime.of(17, 0), room1.id(), "client@example.com");
//        Event event2 = new Event("Event 2", LocalDate.now().plusDays(1), LocalTime.of(8, 0), LocalTime.of(17, 0), room1.id(), "client@example.com");
//        Event event3 = new Event("Event 3", LocalDate.now().plusDays(2), LocalTime.of(8, 0), LocalTime.of(17, 0), room1.id(), "client@example.com");
//        Event event4 = new Event("Event 4", LocalDate.now(), LocalTime.of(8, 0), LocalTime.of(17, 0), room2.id(), "client@example.com");
//        Event event5 = new Event("Event 5", LocalDate.now().plusDays(1), LocalTime.of(8, 0), LocalTime.of(17, 0), room2.id(), "client@example.com");
//        Event event6 = new Event("Event 6", LocalDate.now().plusDays(2), LocalTime.of(8, 0), LocalTime.of(17, 0), room2.id(), "client@example.com");
//        List<Event> events = List.of(event1, event2, event3, event4, event5, event6);
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//
//        LocalDate date = LocalDate.now();
//        Duration duration = Duration.ofMinutes(30);
//        int numberOfPeople = 10;
//
//        // Act
//        List<RoomProposal> proposals = calculator.proposeRoomReservations(date, duration, numberOfPeople);
//
//        // Assert
//        assertTrue(proposals.isEmpty(), "There should be no available proposals when both rooms are occupied.");
//    }
//
//    @Test
//    public void givenMultipleRoomsWithDifferentCapacities_whenProposeRoomReservations_thenBestCapacityFirst() {
//        // Arrange
//        Room room1 = new Room("room1", "Room 1", 10);
//        Room room2 = new Room("room2", "Room 2", 15); // Larger capacity
//        List<Room> rooms = Arrays.asList(room1, room2);
//        List<Event> events = List.of(); // No events
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//
//        LocalDate date = LocalDate.now();
//        Duration duration = Duration.ofMinutes(30);
//        int numberOfPeople = 10;
//
//        // Act
//        List<RoomProposal> proposals = calculator.proposeRoomReservations(date, duration, numberOfPeople);
//
//        // Assert
//        assertFalse(proposals.isEmpty(), "There should be at least one proposal.");
//        assertEquals(room1, proposals.getFirst().room(), "Room 1 should be the first proposal due to it being an exact capacity fit.");
//    }
//
//    @Test
//    public void givenRoomsWithInsufficientCapacity_whenProposeRoomReservations_thenReturnNoProposals() {
//        // Arrange
//        Room room1 = new Room("room1", "Room 1", 5); // Under capacity
//        Room room2 = new Room("room2", "Room 2", 8); // Under capacity
//        List<Room> rooms = Arrays.asList(room1, room2);
//        List<Event> events = List.of(); // No events
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//
//        LocalDate date = LocalDate.now();
//        Duration duration = Duration.ofMinutes(30);
//        int numberOfPeople = 10; // More than both rooms can accommodate
//
//        // Act
//        List<RoomProposal> proposals = calculator.proposeRoomReservations(date, duration, numberOfPeople);
//
//        // Assert
//        assertTrue(proposals.isEmpty(), "There should be no proposals as all rooms have insufficient capacity.");
//    }
//
//    @Test
//    public void givenEventOccupyingRoomButAvailableNextDay_whenProposeRoomReservations_thenReturnNextDayProposal() {
//        // Arrange
//        Room room1 = new Room("room1", "Room 1", 10);
//
//        List<Room> rooms = List.of(room1);
//
//        // Event occupying room1
//        Event event1 = new Event("Event 1", LocalDate.now(), LocalTime.of(8, 0), LocalTime.of(17, 0), room1.id(), "client@example.com");
//        List<Event> events = List.of(event1);
//
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//
//        LocalDate date = LocalDate.now();
//        Duration duration = Duration.ofMinutes(30);
//        int numberOfPeople = 10;
//
//        // Act
//        List<RoomProposal> proposals = calculator.proposeRoomReservations(date, duration, numberOfPeople);
//
//        // Assert
//        assertEquals(LocalDate.now().plusDays(1), proposals.getFirst().date(), "First proposal should be tomorrow.");
//    }
//
//    @Test
//    public void testProposeRoomReservationsWithUnderCapacity() {
//        // Arrange
//        Room room = new Room("room3", "Room 3", 5); // Room with a capacity less than requested
//        List<Room> rooms = Arrays.asList(room);
//        List<Event> events = List.of(); // No events
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//
//        LocalDate date = LocalDate.now();
//        Duration duration = Duration.ofMinutes(30);
//        int numberOfPeople = 10;
//
//        // Act
//        List<RoomProposal> proposals = calculator.proposeRoomReservations(date, duration, numberOfPeople);
//
//        // Assert
//        assertTrue(proposals.isEmpty(), "There should be no proposals as the room has insufficient capacity.");
//    }
//
//}
