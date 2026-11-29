package dbapp;
import java.sql.*;
import java.io.*;
import dbapp.*;

public class Main {
    public static void main(String[] args) {
        try{
            Database.init();
        } catch (SQLException | IOException e) {
            System.out.println(e);
        }
    }
}
