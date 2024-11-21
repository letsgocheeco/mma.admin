package org.helmo.mma.admin.infrastructures;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EventServiceDao {
    private final Connection con;

    public EventServiceDao(Connection con) {
        this.con = con;
    }

    public List<EventServiceDto> findAll() {
        String query = "SELECT * FROM reservation_service";
        List<EventServiceDto> eventServices = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                eventServices.add(new EventServiceDto(rs.getInt("idReservation"), rs.getInt("idService")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return eventServices;
    }

    public void insert(int idReservation, int idService) {
        String query = "INSERT INTO reservation_service (idReservation, idService) VALUES (?, ?)";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, idReservation);
            ps.setInt(2, idService);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
