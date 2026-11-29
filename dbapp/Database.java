package dbapp;
import java.sql.*;
import java.io.*;
import java.nio.file.*;

public class Database {
    static final String SERVER_URL = "jbdc:mysql://localhost:3306/";
    static final String DB_URL = "jbdc:mysql://localhost:3306/venue_management";
    static final String USER = "root";
    static final String PASS = "p@ssword";

    public static void init() throws SQLException, IOException
    {
        // connect to db, create the database if it doesn't exist
        String dbScript = Files.readString(Path.of("venue_management-db.sql"));
        try(Connection conn = DriverManager.getConnection(SERVER_URL,USER,PASS);
            Statement stmt = conn.createStatement();)
        {
            stmt.execute(dbScript);
            
        }
    }

    public static Connection getConnection() throws SQLException
    {
        return DriverManager.getConnection(DB_URL,USER,PASS);
    }
}
