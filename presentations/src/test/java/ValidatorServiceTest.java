import org.helmo.mma.admin.domains.*;
import org.helmo.mma.admin.presentations.ValidationView;
import org.helmo.mma.admin.presentations.ValidatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class ValidatorServiceTest {

    private ValidatorService validatorService;
    private EventService eventService;
    private RoomService roomService;
    private UserService userService;
    private ValidationView validationView;

    @BeforeEach
    public void setUp() {
        validationView = mock(ValidationView.class);
        eventService = mock(EventService.class);
        roomService = mock(RoomService.class);
        userService = mock(UserService.class);
        validatorService = new ValidatorService(validationView, eventService, roomService, userService);
    }

    @Test
    public void givenValidInfo_whenCheckingIsReservationValid_ReturnsTrue() {
        // Arrange
        String[] infoReservation = {
                "rm1", "A123", LocalDate.now().plusDays(2).toString(),
                "10:00", "12:00", "Tennis", "5"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));
        when(userService.getUsers()).thenReturn(List.of(new User("A123", "John Doe", "johndoe@exemple.com")));
        when(eventService.getEvents()).thenReturn(new ArrayList<>());

        // Act
        boolean result = validatorService.isReservationValid(infoReservation);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenInvalidRoomId_whenCheckingIsReservationValid_ReturnsFalse() {
        // Arrange
        String[] infoReservation = {
                "rm2", "A123", LocalDate.now().plusDays(2).toString(),
                "10:00", "12:00", "Tennis", "5"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));
        when(userService.getUsers()).thenReturn(List.of(new User("A123", "John Doe", "johndoe@exemple.com")));
        when(eventService.getEvents()).thenReturn(new ArrayList<>());

        // Act
        boolean result = validatorService.isReservationValid(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenInvalidClientId_whenCheckingIsReservationValid_ReturnsFalse() {
        // Arrange
        String[] infoReservation = {
                "rm1", "A456", LocalDate.now().plusDays(2).toString(),
                "10:00", "12:00", "Tennis", "5"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));
        when(userService.getUsers()).thenReturn(List.of(new User("A123", "John Doe", "johndoe@exemple.com")));
        when(eventService.getEvents()).thenReturn(new ArrayList<>());

        // Act
        boolean result = validatorService.isReservationValid(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenInvalidDateFormat_whenCheckingIsReservationValid_ReturnsFalse() {
        // Arrange
        String[] infoReservation = {
                "rm1", "A123", "2024/11/29",
                "10:00", "12:00", "Tennis", "5"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));
        when(userService.getUsers()).thenReturn(List.of(new User("A123", "John Doe", "johndoe@exemple.com")));
        when(eventService.getEvents()).thenReturn(new ArrayList<>());

        // Act
        boolean result = validatorService.isReservationValid(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenInvalidTimeFormat_whenCheckingIsReservationValid_ReturnsFalse() {
        // Arrange
        String[] infoReservation = {
                "rm1", "A123", LocalDate.now().plusDays(2).toString(),
                "10h00", "12h00", "Tennis", "5"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));
        when(userService.getUsers()).thenReturn(List.of(new User("A123", "John Doe", "johndoe@exemple.com")));
        when(eventService.getEvents()).thenReturn(new ArrayList<>());

        // Act
        boolean result = validatorService.isReservationValid(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenInvalidNumberOfPeople_whenCheckingIsReservationValid_ReturnsFalse() {
        // Arrange
        String[] infoReservation = {
                "rm1", "A123", LocalDate.now().plusDays(2).toString(),
                "10:00", "12:00", "Tennis", "NaN"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));
        when(userService.getUsers()).thenReturn(List.of(new User("A123", "John Doe", "johndoe@exemple.com")));
        when(eventService.getEvents()).thenReturn(new ArrayList<>());

        // Act
        boolean result = validatorService.isReservationValid(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenUnavailableRoom_whenCheckingIsReservationValid_ReturnsFalse() {
        // Arrange
        String[] infoReservation = {
                "rm1", "A123", LocalDate.now().plusDays(2).toString(),
                "10:00", "12:00", "Tennis", "5"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));
        when(userService.getUsers()).thenReturn(List.of(new User("A123", "John Doe", "johndoe@exemple.com")));
        when(eventService.getEvents()).thenReturn(List.of( new Event(
                1, "Meeting A", LocalDate.now().plusDays(2),
                LocalTime.of(10, 0, 0), LocalTime.of(12, 0, 0),
                "rm1", "A123", new ArrayList<>()
        )));

        // Act
        boolean result = validatorService.isReservationValid(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenTooMuchPeople_whenCheckingIsReservationValid_ReturnsFalse() {
        // Arrange
        String[] infoReservation = {
                "rm1", "A123", LocalDate.now().plusDays(2).toString(),
                "10:00", "12:00", "Tennis", "100"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));
        when(userService.getUsers()).thenReturn(List.of(new User("A123", "John Doe", "johndoe@exemple.com")));
        when(eventService.getEvents()).thenReturn(new ArrayList<>());

        // Act
        boolean result = validatorService.isReservationValid(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenValidReservationFormat_whenCheckingReservationFormat_ReturnsTrue() {
        // Arrange
        String[] infoReservation = {
                LocalDate.now().plusDays(2).toString(),
                "rm1",
                "10:00"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));

        // Act
        boolean result = validatorService.checkReservationFormat(infoReservation);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenInvalidDateFormat_whenCheckingReservationFormat_ReturnsTrue() {
        // Arrange
        String[] infoReservation = {
                "2025/11/29",
                "rm1",
                "10:00"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));

        // Act
        boolean result = validatorService.checkReservationFormat(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenInvalidRoomId_whenCheckingReservationFormat_ReturnsTrue() {
        // Arrange
        String[] infoReservation = {
                LocalDate.now().plusDays(2).toString(),
                "rm2", "10:00"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));

        // Act
        boolean result = validatorService.checkReservationFormat(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenInvalidTimeFormat_whenCheckingReservationFormat_ReturnsTrue() {
        // Arrange
        String[] infoReservation = {
                LocalDate.now().plusDays(2).toString(),
                "rm1",
                "NaN"
        };
        when(roomService.getRooms()).thenReturn(List.of(new Room("rm1", "room1", 20)));

        // Act
        boolean result = validatorService.checkReservationFormat(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenSuggestReservationFormat_whenCheckingSuggestReservationFormat_ReturnsTrue() {
        // Arrange
        String[] infoReservation = {
                LocalDate.now().plusDays(2).toString(),
                "5",
                "02:00"
        };

        // Act
        boolean result = validatorService.checkSuggestReservationFormat(infoReservation);

        // Assert
        assertTrue(result);
    }

    @Test
    public void givenInvalidDateFormat_whenCheckingSuggestReservationFormat_ReturnsFalse() {
        // Arrange
        String[] infoReservation = {
                "2025/11/29",
                "5",
                "02:00"
        };

        // Act
        boolean result = validatorService.checkSuggestReservationFormat(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenInvalidNbOfPeopleFormat_whenCheckingSuggestReservationFormat_ReturnsFalse() {
        // Arrange
        String[] infoReservation = {
                LocalDate.now().plusDays(2).toString(),
                "NaN",
                "02:00"
        };

        // Act
        boolean result = validatorService.checkSuggestReservationFormat(infoReservation);

        // Assert
        assertFalse(result);
    }

    @Test
    public void givenInvalidLengthFormat_whenCheckingSuggestReservationFormat_ReturnsFalse() {
        // Arrange
        String[] infoReservation = {
                LocalDate.now().plusDays(2).toString(),
                "10",
                "02h00"
        };

        // Act
        boolean result = validatorService.checkSuggestReservationFormat(infoReservation);

        // Assert
        assertFalse(result);
    }
}
