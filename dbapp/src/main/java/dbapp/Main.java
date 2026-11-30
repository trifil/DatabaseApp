package dbapp;
import java.sql.*;
import java.io.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try{
            Database.init();

            SwingUtilities.invokeLater(() -> {

                Gui gui = new Gui();

                Controller controller = new Controller(gui);
            });
        } catch (SQLException | IOException e) {
            e.printStackTrace();

            JOptionPane.showMessageDialog(null,
                    "Database initialization failed:\n" + e.getMessage());
        }
    }
}
