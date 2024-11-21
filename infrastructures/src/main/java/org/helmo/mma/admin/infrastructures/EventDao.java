package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.Event;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDao {
    private final Connection con;

    public EventDao(Connection con) {
        this.con = con;
    }

    public List<EventDto> findAll() {
        String query = "SELECT * FROM reservation";
        List<EventDto> events = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                events.add(new EventDto(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getDate("date").toLocalDate(),
                        rs.getTime("start").toLocalTime(),
                        rs.getTime("end").toLocalTime(),
                        rs.getString("idRoom"),
                        rs.getString("idUser")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }

    public void insert(EventDto event) {
        String query = "INSERT INTO reservation VALUES(?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, event.id());
            ps.setString(2, event.title());
            ps.setDate(3, Date.valueOf(event.date()));
            ps.setTime(4, Time.valueOf(event.start()));
            ps.setTime(5, Time.valueOf(event.end()));
            ps.setString(6, event.idRoom());
            ps.setString(7, event.idUser());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException();
        }
    }
}
