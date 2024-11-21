package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.Room;
import org.helmo.mma.admin.domains.RoomReader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomDao implements RoomReader {

    private final Connection con;

    public RoomDao(Connection con) {
        this.con = con;
    }

    @Override
    public List<Room> read() {
        String query = "SELECT * FROM room";
        List<Room> rooms = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                rooms.add(new Room(
                   rs.getString("id"),
                   rs.getString("name"),
                   rs.getInt("capacity")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return rooms;
    }
}
