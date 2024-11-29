import org.helmo.mma.admin.domains.User;
import org.helmo.mma.admin.infrastructures.UserDao;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class UserDaoTest {
    private static final String URL = "jdbc:sqlite:C:/bloc2/UE36/mma.admin/infrastructures/src/test/resources/test_db";
    private Connection con;

    @BeforeEach
    public void setUp() throws SQLException {

        String createTableSQL = """
                create table if not exists member (
                id    varchar(20) primary key,
                name  varchar(100) null,
                email varchar(100) null,
                constraint email unique (email)
                );""";

        String insertDataSQL = """
                INSERT INTO member (id, name, email)
                VALUES
                    ('A123456', 'Jean Dupont', 'j.dupont@helmo.be'),
                    ('B234567', 'Marie Dubois', 'm.dubois@helmo.be')
                """;

        con = DriverManager.getConnection(URL);
        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(createTableSQL);
            stmt.executeUpdate(insertDataSQL);
        }
    }

    @AfterEach
    public void tearDown() throws SQLException {
        String deleteFromTableSQL = "DELETE FROM member";
        String dropTableSQL = "DROP TABLE member";

        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(deleteFromTableSQL);
            stmt.executeUpdate(dropTableSQL);
        }

        con.close();
    }

    @Test
    public void givenNonEmptyDb_whenRead_thenShouldReturnUsers() {
        // Arrange
        var userDao = new UserDao(con);
        var user1 = new User("A123456", "Jean Dupont", "j.dupont@helmo.be");
        var user2 = new User("B234567", "Marie Dubois", "m.dubois@helmo.be");

        // Act
        var users = userDao.read();

        // Assert
        assertFalse(users.isEmpty());
        assertEquals(users.getFirst(), user1);
        assertEquals(users.getLast(), user2);
    }
}


