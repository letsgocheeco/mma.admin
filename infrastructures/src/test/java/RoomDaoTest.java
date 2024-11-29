import org.helmo.mma.admin.domains.Room;
import org.helmo.mma.admin.infrastructures.RoomDao;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class RoomDaoTest {
    private static final String URL = "jdbc:sqlite:C:/bloc2/UE36/mma.admin/infrastructures/src/test/resources/test_db";
    private Connection con;

    @BeforeEach
    public void setUp() throws SQLException {

        String createTableSQL = """
                create table if not exists room (
                id       varchar(50) primary key,
                name     varchar(50) null,
                capacity varchar(50) null
                );""";

        String insertDataSQL = """
                INSERT INTO room (id, name, capacity)
            VALUES
                ('LB1', 'Learning Box 1', '20'),
                ('LC1', 'Learning Center 1', '5')
            """;

        con = DriverManager.getConnection(URL);
        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(createTableSQL);
            stmt.executeUpdate(insertDataSQL);
        }
    }

    @AfterEach
    public void tearDown() throws SQLException {
        String deleteFromTableSQL = "DELETE FROM room";
        String dropTableSQL = "DROP TABLE room";

        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(deleteFromTableSQL);
            stmt.executeUpdate(dropTableSQL);
        }

        con.close();
    }

    @Test
    public void givenNonEmptyDb_whenRead_thenShouldReturnRooms() {
        // Arrange
        var roomDao = new RoomDao(con);
        var room1 = new Room("LB1", "Learning Box 1", 20);
        var room2 = new Room("LC1", "Learning Center 1", 5);

        // Act
        var rooms = roomDao.read();

        // Assert
        assertFalse(rooms.isEmpty());
        assertEquals(rooms.getFirst(), room1);
        assertEquals(rooms.getLast(), room2);
    }
}

