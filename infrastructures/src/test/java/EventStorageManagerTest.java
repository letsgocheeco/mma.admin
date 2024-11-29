import org.helmo.mma.admin.domains.Event;
import org.helmo.mma.admin.domains.Service;
import org.helmo.mma.admin.infrastructures.EventStorageManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EventStorageManagerTest {

    private static final String URL = "jdbc:sqlite:C:/bloc2/UE36/mma.admin/infrastructures/src/test/resources/test_db";
    private Connection con;

    @BeforeEach
    public void setUp() throws SQLException {

        String createReservationTableSQL = """
                create table if not exists reservation (
                    id     int primary key,
                    title  varchar(50) null,
                    start  int null,
                    end    int null,
                    idRoom varchar(50) null,
                    idUser varchar(20) not null
                );""";

        String insertReservationtDataSQL = """
                INSERT INTO reservation (id, title, start, end, idRoom, idUser)
            VALUES\s
                (1, 'Meeting A', '2025-11-28 10:00:00', '2024-11-28 11:00:00', 'Room1', 'User1'),
                (2, 'Meeting B', '2025-11-29 12:00:00', '2024-11-29 13:00:00', 'Room2', 'User2'),
                (3, 'Meeting C', '2025-11-30 14:00:00', '2024-11-30 15:00:00', 'Room1', 'User3');
            """;

        String createReservationServiceTableSQL = """
            create table if not exists reservation_service (
                id int primary key,
                idReservation int,
                idService int
            );""";

        String insertReservationServiceDataSQL = """
            INSERT INTO reservation_service (id, idReservation, idService)
            VALUES
                (1, 1, 1),
                (2, 1, 2),
                (3, 2, 1);
            """;

        String createServiceTableSQL = """
                create table if not exists service (
                id int primary key,
                description varchar(50) null
                );""";

        String insertServiceDataSQL = """
                INSERT INTO service (id, description)
            VALUES
                (1, 'Biscuit'),
                (2, 'Cafe')
            """;

        con = DriverManager.getConnection(URL);

        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(createReservationTableSQL);
            stmt.executeUpdate(insertReservationtDataSQL);
            stmt.executeUpdate(createReservationServiceTableSQL);
            stmt.executeUpdate(insertReservationServiceDataSQL);
            stmt.executeUpdate(createServiceTableSQL);
            stmt.executeUpdate(insertServiceDataSQL);
        }
    }

    @AfterEach
    public void tearDown() throws SQLException {
        String deleteFromServiceTableSQL = "DELETE FROM service";
        String dropServiceTableSQL = "DROP TABLE service";
        String deleteFromReservationServiceTableSQL = "DELETE FROM reservation_service";
        String dropReservationServiceTableSQL = "DROP TABLE reservation_service";
        String deleteFromReservationTableSQL = "DELETE FROM reservation";
        String dropReservationTableSQL = "DROP TABLE reservation";
        try (Statement stmt = con.createStatement()) {
            stmt.executeUpdate(deleteFromServiceTableSQL);
            stmt.executeUpdate(dropServiceTableSQL);
            stmt.executeUpdate(deleteFromReservationServiceTableSQL);
            stmt.executeUpdate(dropReservationServiceTableSQL);
            stmt.executeUpdate(deleteFromReservationTableSQL);
            stmt.executeUpdate(dropReservationTableSQL);
        }
    }

    @Test
    public void givenNonEmptyDb_whenRead_thenReturnsEvents() {
        // Arrange
        var eventStorageManager = new EventStorageManager(con);

        var evServ1 = List.of(
                new Service(1, "Biscuit"),
                new Service(2, "Cafe")
        );

        var evServ2 = List.of(
                new Service(1, "Biscuit")
        );

        var ev1 = new Event(1, "Meeting A", LocalDate.of(2025, 11, 28),
                LocalTime.of(10, 0, 0), LocalTime.of(11, 0, 0),
                "Room1", "User1",
                new ArrayList<Service>(evServ1)
        );

        var ev2 = new Event(2, "Meeting B", LocalDate.of(2025, 11, 29),
                LocalTime.of(12, 0, 0), LocalTime.of(13, 0, 0),
                "Room2", "User2",
                new ArrayList<>(evServ2)
        );

        var ev3 = new Event(3, "Meeting C", LocalDate.of(2025, 11, 30),
                LocalTime.of(14, 0, 0), LocalTime.of(15, 0, 0),
                "Room1", "User3",
                new ArrayList<>()
        );

        // Act
        var events = eventStorageManager.read();

        // Assert
        assertFalse(events.isEmpty());
        assertEquals(events.getFirst(), ev1);
        assertEquals(events.get(1), ev2);
        assertEquals(events.getLast(), ev3);
    }

    @Test
    public void givenEvent_whenWrite_thenReadReturnsWrittenEvent() {
        // Arrange
        var eventStorageManager = new EventStorageManager(con);

        var evServ = List.of(
                new Service(1, "Biscuit"),
                new Service(2, "Cafe")
        );


        var event = new Event(4, "Meeting D", LocalDate.of(2025, 12, 5),
                LocalTime.of(10, 0, 0), LocalTime.of(11, 0, 0),
                "Room1", "User1",
                new ArrayList<Service>(evServ)
        );

        // Act
        eventStorageManager.write(event);
        var events = eventStorageManager.read();

        // Assert
        assertEquals(events.getLast(), event);
    }

}
