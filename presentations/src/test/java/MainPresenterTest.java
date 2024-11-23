//import org.helmo.mma.admin.domains.*;
//import org.helmo.mma.admin.presentations.ValidationView;
//import org.helmo.mma.admin.presentations.MainPresenter;
//import org.helmo.mma.admin.presentations.View;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.Duration;
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.List;
//
//import static org.mockito.Mockito.*;
//
//public class MainPresenterTest {
//    private MainPresenter presenter;
//    private View mockView;
//    private UserService mockUserRepository;
//    private EventService mockEventRepository;
//    private RoomService mockRoomRepository;
//    private RoomReservationCalculator mockCalculator;
//    private ValidationView mockErrorView;
//
//
//    @BeforeEach
//    public void setUp() {
//        mockView = mock(View.class);
//        mockUserRepository = mock(UserService.class);
//        mockEventRepository = mock(EventService.class);
//        mockRoomRepository = mock(RoomService.class);
//        mockCalculator = mock(RoomReservationCalculator.class);
//        mockErrorView = mock(ValidationView.class);
//        presenter = new MainPresenter(mockView, mockErrorView,  mockEventRepository, mockUserRepository, mockRoomRepository, mockCalculator);
//    }
//
//    @Test
//    public void shouldExitAppWhenInputIs5() {
//        // Arrange : configure le mock pour renvoyer 5
//        when(mockView.displayMenu()).thenReturn("5");
//
//        // Act : appelle la méthode run() qui contient la boucle
//        presenter.run();
//
//        // Assert : vérifier que displayMenu a été appelé
//        verify(mockView).displayMenu();
//    }
//
//    @Test
//    public void shouldDisplayMenuAndHandleInput() {
//        // Arrange
//        when(mockView.displayMenu()).thenReturn("1", "5"); // Simule la saisie de l'utilisateur : 1 pour afficher le lendemain et 5 pour quitter
//
//        // Act
//        presenter.run();
//
//        // Assert
//        verify(mockView, times(2)).displayMenu();
//        verify(mockView, times(2)).displayGrid(any(), any());
//    }
//
//    @Test
//    public void shouldDisplayEventWhenUserChoosesOption3() {
//        // Arrange
//        User user = new User("A123456", "John", "Doe", "john.doe@example.com");
//        Room room = new Room("rm1", "Room 1", 10);
//        Event event = new Event("Meeting", LocalDate.now().plusDays(1), LocalTime.of(10, 0), LocalTime.of(12,0), "rm1", "john.doe@example.com");
//        List<Event> events = List.of(event);
//        List<Room> rooms = List.of(room);
//
//        when(mockView.displayMenu()).thenReturn("3", "5");
//        when(mockView.askReservation()).thenReturn(new String[] {LocalDate.now().plusDays(1).toString(), "rm1", "10:00"});
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//        when(mockEventRepository.getEventAt(any(), any(), any())).thenReturn(event);
//        when(mockUserRepository.getUser(any())).thenReturn(user);
//        when(mockRoomRepository.getRoom(any())).thenReturn(room);
//
//        try (var mockChecker = mockStatic(InputValidator.class)) {
//            mockChecker.when(() -> InputValidator.checkRoomId(any(), anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkClientId(any(), anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkDate(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkStartTimeAndEndTime(anyString(), anyString(), anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkNumberOfPeople(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkRoomAvaliable(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkRoomCapacity(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkTime(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkEstimatedLength(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.parseDate(anyString())).thenReturn(LocalDate.now().plusDays(1));
//            mockChecker.when(() -> InputValidator.parseTime("10:00")).thenReturn(LocalTime.of(10, 0));
//            mockChecker.when(() -> InputValidator.parseTime("11:00")).thenReturn(LocalTime.of(11, 0));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//        // Act
//        presenter.run();
//
//        // Assert
//        verify(mockView).displayReservation(any(), services);
//    }
//
//    @Test
//    public void givenInvalidInput_whenDiplayEvent_thenInvalidInputErrorMessage() {
//        // Arrange
//        User user = new User("A123456", "John", "Doe", "john.doe@example.com");
//        Room room = new Room("rm1", "Room 1", 10);
//        Event event = new Event("Meeting", LocalDate.now().plusDays(2), LocalTime.of(10, 0), LocalTime.of(12,0), "rm1", "john.doe@example.com");
//        List<Event> events = List.of(event);
//        List<Room> rooms = List.of(room);
//
//        when(mockView.displayMenu()).thenReturn("3", "5");
//        when(mockView.askReservation()).thenReturn(new String[] {LocalDate.now().plusDays(1).toString(), "rm1", "9:00"});
//        when(mockEventRepository.getEvents()).thenReturn(events);
//        when(mockRoomRepository.getRooms()).thenReturn(rooms);
//        when(mockEventRepository.getEventAt(any(), any(), any())).thenReturn(null);
//        when(mockUserRepository.getUser(any())).thenReturn(user);
//        when(mockRoomRepository.getRoom(any())).thenReturn(room);
//
//        try (var mockChecker = mockStatic(InputValidator.class)) {
//            mockChecker.when(() -> InputValidator.checkRoomId(any(), anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkClientId(any(), anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkDate(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkStartTimeAndEndTime(anyString(), anyString(), anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkNumberOfPeople(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkRoomAvaliable(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkRoomCapacity(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkTime(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkEstimatedLength(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.parseDate(anyString())).thenReturn(LocalDate.now().plusDays(1));
//            mockChecker.when(() -> InputValidator.parseTime("10:00")).thenReturn(LocalTime.of(10, 0));
//            mockChecker.when(() -> InputValidator.parseTime("11:00")).thenReturn(LocalTime.of(11, 0));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//
//        // Act
//        presenter.run();
//
//        // Assert
//        verify(mockErrorView).noReservationFound();
//    }
//
//    @Test
//    public void givenValidReservation_whenAddReservation_thenSuccesfullyAddReservation() {
//        // Arrange
//        String[] reservationInfo = {"rm1", "user1", LocalDate.now().plusDays(1).toString(), "10:00", "11:00", "Meeting", "10"};
//        when(mockView.displayMenu()).thenReturn("2", "5");
//        when(mockView.askNewReservation()).thenReturn(reservationInfo);
//        when(mockUserRepository.getEmail(any())).thenReturn("user1@example.com");
//        when(mockRoomRepository.getRooms()).thenReturn(List.of(new Room("rm1", "Room 1", 10)));
//        when(mockEventRepository.getEventAt(any(), any(), any())).thenReturn(null);
//        when(mockUserRepository.getUsers()).thenReturn(List.of(new User("user1", "John", "Doe", "john.doe@example.com")));
//
//        try (var mockChecker = mockStatic(InputValidator.class)) {
//            mockChecker.when(() -> InputValidator.checkRoomId(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkNumberOfPeople(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkRoomAvaliable(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkRoomCapacity(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.parseDate(anyString())).thenReturn(LocalDate.now().plusDays(1));
//            mockChecker.when(() -> InputValidator.parseTime("10:00")).thenReturn(LocalTime.of(10, 0));
//            mockChecker.when(() -> InputValidator.parseTime("11:00")).thenReturn(LocalTime.of(11, 0));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//        // Act
//        presenter.run(); // Lance la méthode run qui gère l'interaction utilisateur
//
//        // Assert
//        verify(mockEventRepository).addEvent(any(), any(), any(), any(), any());
//        verify(mockView).eventWasAdded();
//    }
//
//    @Test
//    public void givenInvalidReservation_whenAddReservation_thenInvalidReservationErrorMessage1() {
//        // Arrange
//        String[] reservationInfo = {"rm2", "user2", LocalDate.now().plusDays(1).toString(), "10:00", "11:00", "Meeting", "10"};
//        when(mockView.displayMenu()).thenReturn("2", "5");
//        when(mockView.askNewReservation()).thenReturn(reservationInfo);
//        when(mockUserRepository.getEmail(any())).thenReturn("user1@example.com");
//        when(mockRoomRepository.getRooms()).thenReturn(List.of(new Room("rm1", "Room 1", 10)));
//        when(mockEventRepository.getEventAt(any(), any(), any())).thenReturn(null);
//        when(mockUserRepository.getUsers()).thenReturn(List.of(new User("user1", "John", "Doe", "john.doe@example.com")));
//
//        try (var mockChecker = mockStatic(InputValidator.class)) {
//            mockChecker.when(() -> InputValidator.checkRoomId(any(), any())).thenReturn(false);
//            mockChecker.when(() -> InputValidator.checkNumberOfPeople(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkRoomAvaliable(any(), any())).thenReturn(false);
//            mockChecker.when(() -> InputValidator.checkRoomCapacity(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.parseDate(anyString())).thenReturn(LocalDate.now().plusDays(1));
//            mockChecker.when(() -> InputValidator.parseTime("10:00")).thenReturn(LocalTime.of(10, 0));
//            mockChecker.when(() -> InputValidator.parseTime("11:00")).thenReturn(LocalTime.of(11, 0));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//        // Act
//        presenter.run(); // Lance la méthode run qui gère l'interaction utilisateur
//
//        // Assert
//        verify(mockErrorView).invalidRoomId();
//    }
//
//    @Test
//    public void givenInvalidReservation_whenAddReservation_thenInvalidReservationErrorMessage2() {
//        // Arrange
//        String[] reservationInfo = {"rm2", "user2", LocalDate.now().plusDays(1).toString(), "10:00", "11:00", "Meeting", "10"};
//        when(mockView.displayMenu()).thenReturn("2", "5");
//        when(mockView.askNewReservation()).thenReturn(reservationInfo);
//        when(mockUserRepository.getEmail(any())).thenReturn("user1@example.com");
//        when(mockRoomRepository.getRooms()).thenReturn(List.of(new Room("rm1", "Room 1", 10)));
//        when(mockEventRepository.getEventAt(any(), any(), any())).thenReturn(null);
//        when(mockUserRepository.getUsers()).thenReturn(List.of(new User("user1", "John", "Doe", "john.doe@example.com")));
//
//        try (var mockChecker = mockStatic(InputValidator.class)) {
//            mockChecker.when(() -> InputValidator.checkRoomId(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkNumberOfPeople(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkRoomAvaliable(any(), any())).thenReturn(false);
//            mockChecker.when(() -> InputValidator.checkRoomCapacity(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.parseDate(anyString())).thenReturn(LocalDate.now().plusDays(1));
//            mockChecker.when(() -> InputValidator.parseTime("10:00")).thenReturn(LocalTime.of(10, 0));
//            mockChecker.when(() -> InputValidator.parseTime("11:00")).thenReturn(LocalTime.of(11, 0));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//        // Act
//        presenter.run(); // Lance la méthode run qui gère l'interaction utilisateur
//
//        // Assert
//        verify(mockErrorView).invalidRoomId();
//    }
//
//    @Test
//    public void givenInvalidReservation_whenAddReservation_thenInvalidReservationErrorMessage3() {
//        // Arrange
//        String[] reservationInfo = {"rm2", "user2", LocalDate.now().plusDays(1).toString(), "10:00", "11:00", "Meeting", "10"};
//        when(mockView.displayMenu()).thenReturn("2", "5");
//        when(mockView.askNewReservation()).thenReturn(reservationInfo);
//        when(mockUserRepository.getEmail(any())).thenReturn("user1@example.com");
//        when(mockRoomRepository.getRooms()).thenReturn(List.of(new Room("rm1", "Room 1", 10)));
//        when(mockEventRepository.getEventAt(any(), any(), any())).thenReturn(null);
//        when(mockUserRepository.getUsers()).thenReturn(List.of(new User("user1", "John", "Doe", "john.doe@example.com")));
//
//        try (var mockChecker = mockStatic(InputValidator.class)) {
//            mockChecker.when(() -> InputValidator.checkRoomId(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkNumberOfPeople(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkRoomAvaliable(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkRoomCapacity(any(), any())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkClientId(any(), any())).thenReturn(false);
//            mockChecker.when(() -> InputValidator.parseDate(anyString())).thenReturn(LocalDate.now().plusDays(1));
//            mockChecker.when(() -> InputValidator.parseTime("10:00")).thenReturn(LocalTime.of(10, 0));
//            mockChecker.when(() -> InputValidator.parseTime("11:00")).thenReturn(LocalTime.of(11, 0));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//        // Act
//        presenter.run(); // Lance la méthode run qui gère l'interaction utilisateur
//
//        // Assert
//        verify(mockErrorView).invalidRoomId();
//    }
//
//    @Test
//    public void shouldSuggest() {
//        // Arrange
//        String[] infoRes = {LocalDate.now().plusDays(1).toString(), "10", "01:00"};
//        RoomProposal proposal = new RoomProposal(new Room("rm1", "Room 1", 10), LocalDate.now().plusDays(1), LocalTime.of(8,0), LocalTime.of(9,0));
//        when(mockView.displayMenu()).thenReturn("4", "5");
//        when(mockView.askSuggestReservation()).thenReturn(infoRes);
//        when(mockRoomRepository.getRooms()).thenReturn(List.of(new Room("rm1", "Room 1", 10)));
//        when(mockEventRepository.getEvents()).thenReturn(List.of());
//        when(mockCalculator.proposeRoomReservations(LocalDate.now().plusDays(1), Duration.ofHours(1), 10)).thenReturn(List.of(proposal));
//
//        try (var mockChecker = mockStatic(InputValidator.class)) {
//            mockChecker.when(() -> InputValidator.checkDate(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkNumberOfPeople(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkEstimatedLength(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.parseDate(LocalDate.now().plusDays(1).toString())).thenReturn(LocalDate.now().plusDays(1));
//            mockChecker.when(() -> InputValidator.parseTime("01:00")).thenReturn(LocalTime.of(11, 0));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//        // Act
//        presenter.run();
//
//        // Assert
//        verify(mockView).displayProposal(any());
//    }
//
//    @Test
//    public void shouldNotSuggestWithWrongNumberOfPeople() {
//        // Arrange
//        String[] infoRes = {LocalDate.now().plusDays(1).toString(), "-10", "1:00"};
//        RoomProposal proposal = new RoomProposal(new Room("rm1", "Room 1", 10), LocalDate.now().plusDays(1), LocalTime.of(8,0), LocalTime.of(9,0));
//        when(mockView.displayMenu()).thenReturn("4", "5");
//        when(mockView.askSuggestReservation()).thenReturn(infoRes);
//        when(mockRoomRepository.getRooms()).thenReturn(List.of(new Room("rm1", "Room 1", 10)));
//        when(mockEventRepository.getEvents()).thenReturn(List.of());
//        when(mockCalculator.proposeRoomReservations(LocalDate.now().plusDays(1), Duration.ofHours(1), 10)).thenReturn(List.of(proposal));
//
//        try (var mockChecker = mockStatic(InputValidator.class)) {
//            mockChecker.when(() -> InputValidator.checkDate(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkNumberOfPeople(anyString())).thenReturn(false);
//            mockChecker.when(() -> InputValidator.checkEstimatedLength("1:0")).thenReturn(false);
//            mockChecker.when(() -> InputValidator.parseDate(LocalDate.now().plusDays(1).toString())).thenReturn(LocalDate.now().plusDays(1));
//            mockChecker.when(() -> InputValidator.parseTime("1:00")).thenReturn(LocalTime.of(11, 0));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//        // Act
//        presenter.run();
//
//        // Assert
//        verify(mockErrorView).invalidNumberOfPeople();
//    }
//
//    @Test
//    public void shouldNotSuggestWithWrongDurationFormat() {
//        // Arrange
//        String[] infoRes = {LocalDate.now().plusDays(1).toString(), "10", "1:00"};
//        RoomProposal proposal = new RoomProposal(new Room("rm1", "Room 1", 10), LocalDate.now().plusDays(1), LocalTime.of(8,0), LocalTime.of(9,0));
//        when(mockView.displayMenu()).thenReturn("4", "5");
//        when(mockView.askSuggestReservation()).thenReturn(infoRes);
//        when(mockRoomRepository.getRooms()).thenReturn(List.of(new Room("rm1", "Room 1", 10)));
//        when(mockEventRepository.getEvents()).thenReturn(List.of());
//        when(mockCalculator.proposeRoomReservations(LocalDate.now().plusDays(1), Duration.ofHours(1), 10)).thenReturn(List.of(proposal));
//
//        try (var mockChecker = mockStatic(InputValidator.class)) {
//            mockChecker.when(() -> InputValidator.checkDate(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkNumberOfPeople(anyString())).thenReturn(true);
//            mockChecker.when(() -> InputValidator.checkEstimatedLength("1:0")).thenReturn(false);
//            mockChecker.when(() -> InputValidator.parseDate(LocalDate.now().plusDays(1).toString())).thenReturn(LocalDate.now().plusDays(1));
//            mockChecker.when(() -> InputValidator.parseTime("1:00")).thenReturn(LocalTime.of(11, 0));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//        // Act
//        presenter.run();
//
//        // Assert
//        verify(mockErrorView).invalidEstimatedLength();
//    }
//
//    @Test
//    public void shouldDisplayInvalidInput() {
//        // Arrange
//        when(mockView.displayMenu()).thenReturn("invalidInput", "5");
//
//        //Act
//        presenter.run();
//
//        //Assert
//        verify(mockErrorView).invalidInput();
//    }
//
//}
