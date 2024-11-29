import org.helmo.mma.admin.infrastructures.EventDao;
import org.helmo.mma.admin.infrastructures.EventDto;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

public class EventDaoTest {
    private static final String URL = "jdbc:sqlite:C:/bloc2/UE36/mma.admin/infrastructures/src/test/resources/test_db";
    private Connection con;

    @BeforeEach
    public void setUp() throws SQLException {

        String createTableSQL = """
                create table if not exists reservation (
                    id     int primary key,
                    title  varchar(50) null,
                    start  int null,
                    end    int null,
                    idRoom varchar(50) null,
                    idUser varchar(20) not null
                );""";

        String insertDataSQL = """
                INSERT INTO reservation (id, title, start, end, idRoom, idUser)
            VALUES\s
                (1, 'Meeting A', '2025-11-28 10:00:00', '2024-11-28 11:00:00', 'Room1', 'User1'),
                (2, 'Meeting B', '2025-11-29 12:00:00', '2024-11-29 13:00:00', 'Room2', 'User2'),
                (3, 'Meeting C', '2025-11-30 14:00:00', '2024-11-30 15:00:00', 'Room1', 'User3');
            """;

        con = DriverManager.getConnection(URL);
        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(createTableSQL);
            stmt.executeUpdate(insertDataSQL);
        }
    }

    @AfterEach
    public void tearDown() throws SQLException {
        String deleteFromTableSQL = "DELETE FROM reservation";
        String dropTableSQL = "DROP TABLE reservation";

        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(deleteFromTableSQL);
            stmt.executeUpdate(dropTableSQL);
        }

        con.close();
    }

    @Test
    public void givenNonEmptyDb_whenFindAll_thenShouldReturnEvents() {
        // Arrange
        var eventDao = new EventDao(con);
        var ev1 = new EventDto(1, "Meeting A",
                LocalDate.of(2025,11,28),
                LocalTime.of(10,0,0),
                LocalTime.of(11,0,0),
                "Room1",
                "User1");
        var ev2 = new EventDto(2, "Meeting B",
                LocalDate.of(2025,11,29),
                LocalTime.of(12,0,0),
                LocalTime.of(13,0,0),
                "Room2",
                "User2");
        var ev3 = new EventDto(3, "Meeting C",
                LocalDate.of(2025,11,30),
                LocalTime.of(14,0,0),
                LocalTime.of(15,0,0),
                "Room1",
                "User3");

        // Act
        var events = eventDao.findAll();

        // Assert
        assertFalse(events.isEmpty());
        assertTrue(events.contains(ev1));
        assertTrue(events.contains(ev2));
        assertTrue(events.contains(ev3));
    }

    @Test
    public void givenNonEmptyDb_whenInsert_thenShouldInsert() {
        // Arrange
        var eventDao = new EventDao(con);
        var ev = new EventDto(4,"Event",
                LocalDate.of(2025, 11, 28),
                LocalTime.of(10,30),
                LocalTime.of(11,00),
                "Room1", "User1");

        // Act
        eventDao.insert(ev);

        // Assert
        assertTrue(eventDao.findAll().contains(ev));
    }
}
