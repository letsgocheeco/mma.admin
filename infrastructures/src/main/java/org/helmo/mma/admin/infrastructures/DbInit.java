package org.helmo.mma.admin.infrastructures;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbInit {

    private final String url;
    private final String username;
    private final String password;

    public DbInit(String url, String username, String password) {
        this.url = "jdbc:mysql://" + url + "/" + username;
        this.username = username;
        this.password = password;
    }

    public Connection init() {
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
