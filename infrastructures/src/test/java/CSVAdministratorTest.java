import org.helmo.mma.admin.domains.Room;
import org.helmo.mma.admin.domains.User;
import org.helmo.mma.admin.infrastructures.CSVAdministrator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CSVAdministratorTest {

    private CSVAdministrator csvAdministrator;
    private Path userPath;
    private Path roomPath;

    @BeforeEach
    void setUp() throws IOException {
        userPath = Files.createTempFile("test_users", ".csv");
        roomPath = Files.createTempFile("test_rooms", ".csv");

        // Write example CSV headers and data to the temp files
        Files.write(userPath, List.of("id,firstName,lastName,email",
                "user1,John,Doe,john.doe@example.com",
                "user2,Jane,Smith,jane.smith@example.com"));

        Files.write(roomPath, List.of("id,name,capacity",
                "room1,Conference Room,10",
                "room2,Meeting Room,20"));

        csvAdministrator = new CSVAdministrator(userPath.toString(), roomPath.toString());
    }

    @Test
    void testReadUserFile_ShouldReturnListOfUsers() throws IOException {
        // Action: read users from the CSV file
        List<User> users = csvAdministrator.readUserFile();

        // Verification: should return the expected list of users
        assertEquals(2, users.size());
        assertEquals("user1", users.get(0).id());
        assertEquals("John", users.get(0).firstName());
        assertEquals("Doe", users.get(0).lastName());
        assertEquals("john.doe@example.com", users.get(0).email());
    }

    @Test
    void testReadRoomFile_ShouldReturnListOfRooms() throws IOException {
        // Action: read rooms from the CSV file
        List<Room> rooms = csvAdministrator.readRoomFile();

        // Verification: should return the expected list of rooms
        assertEquals(2, rooms.size());
        assertEquals("room1", rooms.get(0).id());
        assertEquals("Conference Room", rooms.get(0).name());
        assertEquals(10, rooms.get(0).capacity());
    }

    @Test
    void testWriteUserFile_ShouldWriteCorrectly() throws IOException {
        // Prepare users to write
        List<User> users = new ArrayList<>();
        users.add(new User("user3", "Alice", "Johnson", "alice.johnson@example.com"));

        // Action: write users to the CSV file
        csvAdministrator.writeUserFile(users);

        // Verify by reading back the file
        List<User> readUsers = csvAdministrator.readUserFile();
        assertEquals(1, readUsers.size());
        assertEquals("user3", readUsers.get(0).id());
        assertEquals("Alice", readUsers.get(0).firstName());
        assertEquals("Johnson", readUsers.get(0).lastName());
        assertEquals("alice.johnson@example.com", readUsers.get(0).email());
    }

    @Test
    void testWriteRoomFile_ShouldWriteCorrectly() throws IOException {
        // Prepare rooms to write
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("room3", "Lecture Hall", 30));

        // Action: write rooms to the CSV file
        csvAdministrator.writeRoomFile(rooms);

        // Verify by reading back the file
        List<Room> readRooms = csvAdministrator.readRoomFile();
        assertEquals(1, readRooms.size());
        assertEquals("room3", readRooms.get(0).id());
        assertEquals("Lecture Hall", readRooms.get(0).name());
        assertEquals(30, readRooms.get(0).capacity());
    }

    @AfterEach
    void tearDown() throws IOException {
        // Clean up temporary files
        Files.deleteIfExists(userPath);
        Files.deleteIfExists(roomPath);
    }
}
