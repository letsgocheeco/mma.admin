//import org.helmo.mma.admin.domains.Room;
//import org.helmo.mma.admin.domains.User;
//import org.junit.jupiter.api.*;
//import java.io.IOException;
//import java.util.List;
//
//public class CSVAdministratorTest {
//
//    private CSVAdministrator csvAdministrator;
//
//    @BeforeEach
//    public void setUp() {
//        // Initialize CSVAdministrator with paths to test CSV files in resources
//        String userPath = "src/test/resources/test_users.csv";
//        String roomPath = "src/test/resources/test_rooms.csv";
//        csvAdministrator = new CSVAdministrator(userPath, roomPath);
//    }
//
//    @Test
//    public void givenEmptyUsersFile_whenWritingUsersFileAndReading_thenReturnCorrectUsers() throws IOException {
//        // Arrange
//        csvAdministrator.writeUserFile(List.of()); // Writes empty file
//
//        // Act
//        csvAdministrator.writeUserFile(List.of(
//                new User("1", "John", "Doe", "john.doe@example.com"),
//                new User("2", "Jane", "Smith", "jane.smith@example.com")
//        ));
//        var users = csvAdministrator.readUserFile();
//
//        // Assert
//        assertEquals(2, users.size());
//        assertEquals("1", users.getFirst().id());
//        assertEquals("John", users.getFirst().firstName());
//        assertEquals("Doe", users.getFirst().lastName());
//        assertEquals("john.doe@example.com", users.getFirst().email());
//
//        assertEquals("2", users.get(1).id());
//        assertEquals("Jane", users.get(1).firstName());
//        assertEquals("Smith", users.get(1).lastName());
//        assertEquals("jane.smith@example.com", users.get(1).email());
//    }
//
//    @Test
//    public void givenEmptyRoomsFile_whenWritingRoomsFileAndReading_thenReturnCorrectRooms() throws IOException {
//        // Arrange
//        csvAdministrator.writeRoomFile(List.of()); // Writes empty file
//
//        // Act
//        csvAdministrator.writeRoomFile(List.of(
//                new Room("room1", "Conference Room A", 20),
//                new Room("room2", "Meeting Room B", 15)
//        ));
//        var rooms = csvAdministrator.readRoomFile();
//
//        // Assert
//        assertEquals(2, rooms.size());
//        assertEquals("room1", rooms.getFirst().id());
//        assertEquals("Conference Room A", rooms.getFirst().name());
//        assertEquals(20, rooms.getFirst().capacity());
//
//        assertEquals("room2", rooms.get(1).id());
//        assertEquals("Meeting Room B", rooms.get(1).name());
//        assertEquals(15, rooms.get(1).capacity());
//    }
//
//    @Test
//    public void givenUsers_whenWritingEmptyFile_thenOverWritesUsersAndWriteEmptyFile() {
//        // Arrange
//        csvAdministrator.writeUserFile(List.of(
//                new User("1", "John", "Doe", "john.doe@example.com"),
//                new User("2", "Jane", "Smith", "jane.smith@example.com")
//        ));
//
//        // Act
//        csvAdministrator.writeUserFile(List.of()); // Writes empty file
//        var users = csvAdministrator.readUserFile();
//
//        // Assert
//        assertTrue(users.isEmpty());
//    }
//
//    @Test
//    public void givenRooms_whenWritingEmptyFile_thenOverWritesRoomsAndWriteEmptyFile() {
//        // Arrange
//        csvAdministrator.writeRoomFile(List.of(
//                new Room("room1", "Conference Room A", 20),
//                new Room("room2", "Meeting Room B", 15)
//        ));
//
//        // Act
//        csvAdministrator.writeRoomFile(List.of()); // Writes empty file
//        var rooms = csvAdministrator.readRoomFile();
//
//        // Assert
//        assertTrue(rooms.isEmpty());
//    }
//
//}
