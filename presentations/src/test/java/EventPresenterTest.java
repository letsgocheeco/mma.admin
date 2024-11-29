import org.helmo.mma.admin.domains.*;
import org.helmo.mma.admin.presentations.EventPresenter;
import org.helmo.mma.admin.presentations.ValidatorService;
import org.helmo.mma.admin.presentations.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

public class EventPresenterTest {

    private View view;
    private ValidatorService validatorService;
    private EventService eventService;
    private ServiceService serviceService;
    private UserService userService;
    private RoomService roomService;
    private EventPresenter eventPresenter;

    @BeforeEach
    public void setUp() {
        view = mock(View.class);
        validatorService = mock(ValidatorService.class);
        eventService = mock(EventService.class);
        serviceService = mock(ServiceService.class);
        userService = mock(UserService.class);
        roomService = mock(RoomService.class);
        eventPresenter = new EventPresenter(view, validatorService, serviceService, eventService, userService, roomService);
    }

    @Test
    public void givenValidReservationInfoWithService_whenAddReservation_thenReturnEventDate() {
        var eventDate = LocalDate.now().plusDays(2);
        // Arrange
        String[] infoReservation = {
            "rm1", "A123", eventDate.toString(),
            "10:00", "10:30", "Meeting A", "10",
        };

        String[] reservationServices = {
            "o"
        };

        when(view.askNewReservation()).thenReturn(infoReservation);
        when(view.askNewReservationServices(anyList())).thenReturn(reservationServices);
        when(serviceService.getServices()).thenReturn(java.util.List.of(new Service(1, "Biscuit")));
        when(eventService.getMaxId()).thenReturn(0);
        when(validatorService.isReservationValid(any(String[].class))).thenReturn(true);

        // Act
        var date = eventPresenter.addReservation();

        // Assert
        assertEquals(date, eventDate);
    }

    @Test
    public void givenValidReservationInfoWithoutService_whenAddReservation_thenReturnEventDate() {
        var eventDate = LocalDate.now().plusDays(2);
        // Arrange
        String[] infoReservation = {
                "rm1", "A123", eventDate.toString(),
                "10:00", "10:30", "Meeting A", "10",
        };

        String[] reservationServices = {
                "n"
        };

        when(view.askNewReservation()).thenReturn(infoReservation);
        when(view.askNewReservationServices(anyList())).thenReturn(reservationServices);
        when(serviceService.getServices()).thenReturn(java.util.List.of(new Service(1, "Biscuit")));
        when(eventService.getMaxId()).thenReturn(0);
        when(validatorService.isReservationValid(any(String[].class))).thenReturn(true);

        // Act
        var date = eventPresenter.addReservation();

        // Assert
        assertEquals(date, eventDate);
    }

    @Test
    public void givenInvalidReservationInfo_whenAddReservation_thenReturnTodayDate() {
        var eventDate = LocalDate.now().plusDays(2);
        // Arrange
        String[] infoReservation = {
                "NotAnId", "A123", eventDate.toString(),
                "10:00", "10:30", "Meeting A", "10",
        };

        String[] reservationServices = {
                "o"
        };

        when(view.askNewReservation()).thenReturn(infoReservation);
        when(view.askNewReservationServices(anyList())).thenReturn(reservationServices);
        when(serviceService.getServices()).thenReturn(java.util.List.of(new Service(1, "Biscuit")));
        when(eventService.getMaxId()).thenReturn(0);
        when(validatorService.isReservationValid(any(String[].class))).thenReturn(false);

        // Act
        var date = eventPresenter.addReservation();

        // Assert
        assertEquals(date, LocalDate.now());
    }

    @Test
    public void givenValidReservationInfo_whenDisplayReservation_thenReturnEventDate() {
        // Arrange
        String[] infoReservation = {
                LocalDate.now().plusDays(2).toString(),
                "rm1", "10:30"
        };
        when(view.askReservation()).thenReturn(infoReservation);
        when(validatorService.checkReservationFormat(any(String[].class))).thenReturn(true);
        try {
            when(eventService.getEventAt(
                    LocalDate.now().plusDays(2),
                    LocalTime.parse("10:30"), "rm1")
            ).thenReturn(new Event(
                    1, "Meeting", LocalDate.now(),
                    LocalTime.of(10, 0), LocalTime.of(11, 0),
                    "rm1", "user1", new ArrayList<>()
            ));
        } catch (EventNotFoundException e) {
            e.printStackTrace();
        }
        when(userService.getUser("user1")).thenReturn(new User("A123", "John Doe", "johndoe@exemple.com"));
        when(roomService.getRoom("rm1")).thenReturn(new Room("rm1", "room1", 25));


        // Act
        eventPresenter.displayReservation();

        // Assert
        verify(view).displayReservation(any(String[].class), anyList());
    }

    @Test
    public void givenDate_whenShowGrid_displayGrid() {
        // Arrange
        var date = LocalDate.now().plusDays(2);
        when(roomService.getRooms()).thenReturn(java.util.List.of(new Room("rm1", "room1", 25)));
        when(eventService.eventAt(any(LocalDate.class), any(LocalTime.class), anyString())).thenReturn(false);

        // Act
        eventPresenter.showGrid(date);

        // Assert
        verify(view).displayGrid(any(String[][].class), anyString());
    }
}
