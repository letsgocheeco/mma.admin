package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.User;
import org.helmo.mma.admin.domains.UserReader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDao implements UserReader {
    private final Connection con;

    public UserDao(Connection con) {
        this.con = con;
    }

    @Override
    public List<User> read() {
        String query = "SELECT * FROM member";
        List<User> users = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                users.add(new User(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
}
