//import org.helmo.mma.admin.domains.Room;
//import org.helmo.mma.admin.domains.RoomService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//class RoomRepositoryTest {
//
//    private RoomService roomRepository;
//    private FileAdministrator mockFileAdministrator;
//
//    @BeforeEach
//    void setUp() {
//        // Arrange
//        mockFileAdministrator = mock(FileAdministrator.class);
//        roomRepository = new RoomService(mockFileAdministrator);
//    }
//
//    @Test
//    void givenNoRooms_whenReadRoomsFromFile_thenRoomsListIsEmpty() {
//        // Arrange
//        when(mockFileAdministrator.readRoomFile()).thenReturn(new ArrayList<>());
//
//        // Act
//        roomRepository.readRoomsFromFile();
//        List<Room> actualRooms = roomRepository.getRooms();
//
//        // Assert
//        assertNotNull(actualRooms, "Rooms list should not be null.");
//        assertTrue(actualRooms.isEmpty(), "Expected rooms list to be empty.");
//    }
//
//    @Test
//    void givenRoomsInFile_whenReadRoomsFromFile_thenReturnRooms() {
//        // Arrange
//        Room room1 = new Room("Room1", "Conference Room", 20);
//        Room room2 = new Room("Room2", "Meeting Room", 10);
//        List<Room> expectedRooms = List.of(room1, room2);
//
//        when(mockFileAdministrator.readRoomFile()).thenReturn(expectedRooms);
//
//        // Act
//        roomRepository.readRoomsFromFile();
//        List<Room> actualRooms = roomRepository.getRooms();
//
//        // Assert
//        assertEquals(expectedRooms.size(), actualRooms.size(), "Expected size of the rooms list to match.");
//        assertTrue(actualRooms.containsAll(expectedRooms), "Expected rooms to match.");
//    }
//
//    @Test
//    void givenRoomExists_whenGetRoomCalled_thenReturnRoom() {
//        // Arrange
//        Room room = new Room("Room1", "Conference Room", 20);
//        List<Room> rooms = List.of(room);
//        when(mockFileAdministrator.readRoomFile()).thenReturn(rooms); // Simulate loading rooms
//
//        // Act
//        roomRepository.readRoomsFromFile(); // Load rooms from the mock
//        Room foundRoom = roomRepository.getRoom("Room1");
//
//        // Assert
//        assertNotNull(foundRoom, "Expected to find the room.");
//        assertEquals(room.id(), foundRoom.id(), "Expected to find the correct room.");
//    }
//
//    @Test
//    void givenRoomDoesNotExist_whenGetRoomCalled_thenReturnNull() {
//        // Arrange
//        Room room = new Room("Room1", "Conference Room", 20);
//        List<Room> rooms = List.of(room);
//        when(mockFileAdministrator.readRoomFile()).thenReturn(rooms); // Simulate loading rooms
//
//        // Act
//        roomRepository.readRoomsFromFile(); // Load rooms from the mock
//        Room foundRoom = roomRepository.getRoom("Room2");
//
//        // Assert
//        assertNull(foundRoom, "Expected not to find any room with the specified ID.");
//    }
//}
