package com.shadex.zoologix.connection;

import com.sun.jdi.connect.spi.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class MySQL {

    private static java.sql.Connection connection;

    public static void CreateConnection() throws Exception {

        if (connection == null) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zoo_final", "root", "dew@#Mysql12");
        }

    }

    public static ResultSet executeSearch(String query) throws Exception {
        CreateConnection();
        return connection.createStatement().executeQuery(query);
    }

    public static Integer executeIUD(String query) throws Exception {
        CreateConnection();
        return connection.createStatement().executeUpdate(query);
    }
}
