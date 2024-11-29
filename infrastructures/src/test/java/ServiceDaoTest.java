import org.helmo.mma.admin.domains.Service;
import org.helmo.mma.admin.infrastructures.ServiceDao;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ServiceDaoTest {
    private static final String URL = "jdbc:sqlite:C:/bloc2/UE36/mma.admin/infrastructures/src/test/resources/test_db";
    private Connection con;

    @BeforeEach
    public void setUp() throws SQLException {

        String createTableSQL = """
                create table if not exists service (
                id int primary key,
                description varchar(50) null
                );""";

        String insertDataSQL = """
                INSERT INTO service (id, description)
            VALUES
                (1, 'Biscuit'),
                (2, 'Cafe')
            """;

        con = DriverManager.getConnection(URL);
        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(createTableSQL);
            stmt.executeUpdate(insertDataSQL);
        }
    }

    @AfterEach
    public void tearDown() throws SQLException {
        String deleteFromTableSQL = "DELETE FROM service";
        String dropTableSQL = "DROP TABLE service";

        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(deleteFromTableSQL);
            stmt.executeUpdate(dropTableSQL);
        }

        con.close();
    }

    @Test
    public void givenNonEmptyDb_whenRead_thenShouldReturnServices() {
        // Arrange
        var serviceDao = new ServiceDao(con);
        var serv1 = new Service(1, "Biscuit");
        var serv2 = new Service(2, "Cafe");

        // Act
        var services = serviceDao.read();

        // Assert
        assertFalse(services.isEmpty());
        assertEquals(services.getFirst(), serv1);
        assertEquals(services.getLast(), serv2);
    }
}

