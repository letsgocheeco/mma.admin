import org.helmo.mma.admin.domains.Room;
import org.helmo.mma.admin.domains.RoomReader;
import org.helmo.mma.admin.domains.RoomService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RoomServiceTest {

    private RoomReader roomReader;

    @BeforeEach
    void setUp() {
        // Arrange
        roomReader = mock(RoomReader.class);
    }

    @Test
    void givenNoRooms_whenReadRoomsFromFile_thenRoomsListIsEmpty() {
        // Arrange
        when(roomReader.read()).thenReturn(new ArrayList<>());

        // Act
        var roomService = new RoomService(roomReader);
        List<Room> actualRooms = roomService.getRooms();

        // Assert
        assertTrue(actualRooms.isEmpty());
    }

    @Test
    void givenRoomsInFile_whenReadRoomsFromFile_thenReturnRooms() {
        // Arrange
        Room room1 = new Room("Room1", "Conference Room", 20);
        Room room2 = new Room("Room2", "Meeting Room", 10);
        List<Room> expectedRooms = new ArrayList<>(List.of(room1, room2));

        when(roomReader.read()).thenReturn(expectedRooms);

        // Act
        var roomService = new RoomService(roomReader);
        List<Room> actualRooms = roomService.getRooms();

        // Assert
        assertEquals(expectedRooms.size(), actualRooms.size());
        assertTrue(actualRooms.containsAll(expectedRooms));
    }

    @Test
    void givenRoomExists_whenGetRoomCalled_thenReturnRoom() {
        // Arrange
        Room room = new Room("Room1", "Conference Room", 20);
        List<Room> rooms = List.of(room);
        when(roomReader.read()).thenReturn(rooms); // Simulate loading rooms

        // Act
        var roomService = new RoomService(roomReader);
        Room foundRoom = roomService.getRoom("Room1");

        // Assert
        assertEquals(room.id(), foundRoom.id());
    }

    @Test
    void givenRoomDoesNotExist_whenGetRoomCalled_thenReturnNull() {
        // Arrange
        Room room = new Room("Room1", "Conference Room", 20);
        List<Room> rooms = List.of(room);
        when(roomReader.read()).thenReturn(rooms); // Simulate loading rooms

        // Act
        var roomService = new RoomService(roomReader);
        Room foundRoom = roomService.getRoom("Room2");

        // Assert
        assertNull(foundRoom, "Expected not to find any room with the specified ID.");
    }
}
