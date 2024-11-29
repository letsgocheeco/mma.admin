import org.helmo.mma.admin.infrastructures.EventServiceDao;
import org.helmo.mma.admin.infrastructures.EventServiceDto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EventServiceDaoTest {
    private static final String URL = "jdbc:sqlite:C:/bloc2/UE36/mma.admin/infrastructures/src/test/resources/test_db";
    private Connection con;

    @BeforeEach
    public void setUp() throws SQLException {

        String createTableSQL = """
            create table if not exists reservation_service (
                id int primary key,
                idReservation int,
                idService int
            );""";

        String insertDataSQL = """
            INSERT INTO reservation_service (id, idReservation, idService)
            VALUES
                (1, 2, 3),
                (4, 5, 6),
                (7, 8, 9);
            """;

        con = DriverManager.getConnection(URL);
        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(createTableSQL);
            stmt.executeUpdate(insertDataSQL);
        }
    }

    @AfterEach
    public void tearDown() throws SQLException {
        String deleteFromTableSQL = "DELETE FROM reservation_service";
        String dropTableSQL = "DROP TABLE reservation_service";

        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(deleteFromTableSQL);
            stmt.executeUpdate(dropTableSQL);
        }
        con.close();
    }

    @Test
    public void givenNonEmptyDb_whenFindAll_thenReturnsEventService() {
        // Arrange
        var eventServiceDao = new EventServiceDao(con);
        var es1 = new EventServiceDto(2,3);
        var es2 = new EventServiceDto(2,3);
        var es3 = new EventServiceDto(2,3);

        // Act
        var services = eventServiceDao.findAll();

        // Assert
        assertFalse(services.isEmpty());
        assertTrue(services.contains(es1));
        assertTrue(services.contains(es2));
        assertTrue(services.contains(es3));
    }

    @Test
    public void givenNonEmptyDb_whenInsert_shouldInsert() {
        // Arrange
        var eventServiceDao = new EventServiceDao(con);
        var es1 = new EventServiceDto(2,3);

        // Act
        eventServiceDao.insert(es1.idReservation(), es1.idService());

        // Assert
        assertTrue(eventServiceDao.findAll().contains(es1));
    }

}
