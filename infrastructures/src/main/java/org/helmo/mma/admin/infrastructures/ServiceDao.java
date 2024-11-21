package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.Service;
import org.helmo.mma.admin.domains.ServiceReader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServiceDao implements ServiceReader {

    private final Connection con;

    public ServiceDao(Connection con) { this.con = con; }

    @Override
    public List<Service> read() {
        String query = "select * from service";
        List<Service> services = new ArrayList<Service>();
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                services.add(new Service(
                        rs.getInt("id"),
                        rs.getString("description")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return services;
    }
}
