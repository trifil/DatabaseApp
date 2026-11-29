package dbapp;
import dbapp.Database;
import java.util.*;
import java.sql.*;
import java.io.*;
import javax.swing.*;
import java.awt.event.*;

/*
    Notes:
    - Main idea when executing an sql line: 
        Statement = <ACTION> <table> (<columns>,...) VALUES (?,..col)
        prepareStatement(Statement)
        Statement.setString(<colNumber>, <value>)
 */

public class Controller implements ActionListener{
    private static Map<String,String[]> TABLES = new HashMap<>(Map.of(
        "bookings", new String[]{"booking_ID","member_ID","venue_ID","employee_ID","booking_date","start_time","end_time"},
        "employees", new String[]{"employee_ID","first_name","last_name","department","contact_num","date_hired","employment_status"},
        "members", new String[]{"member_ID","first_name","last_name","contact_num","date_joined","expiration_date","membership_status"},
        "rental", new String[]{"rental_ID","member_ID","equipment_ID","equipment_type","rental_fee","quantity_rented","start_date","end_date","return_status"},
        "venues", new String[]{"venue_id","venue_name","sport_type","hourly_rate","capacity","availability_status"}
    ));

    // Button Listeners
    @Override 
    public void actionPerformed(ActionEvent e)
    {
        String actionCmd = e.getActionCommand();
        String table = actionCmd.substring(0,actionCmd.lastIndexOf('_'));   // "<tableName>" _ ...
        String action = actionCmd.substring(actionCmd.lastIndexOf('_')+1);  // ... _ "<action>"
        
        
        switch(action)
        {
            case "add" -> {
                String[] inputs = InputWindow.askInput(table,TABLES.get(table));
                add(table, inputs);
            } 
            case "update" -> {
                String[] inputs = InputWindow.askUpdate(table,TABLES.get(table));
                update(table,inputs);
            }
            case "delete" -> {
                int id = InputWindow.askDelete(TABLES.get(table)[0]);
                delete(table,id);
            }
        }
    }

    public void add(String table, String[] inputs)
    {
        String[] cols = TABLES.get(table);
 
        String sql = "INSERT INTO " + table + " (" + String.join(", ",cols) + ") VALUES ("
                    + "?" + ", ?".repeat(cols.length-1) + ")";
        try{
            Connection conn = Database.getConnection();
            PreparedStatement stmnt = conn.prepareStatement(sql);

            for(int i=0;i<inputs.length;i++)
            {
                stmnt.setString(i+1, inputs[i]);
            }
            stmnt.executeUpdate();
        } catch (Exception e)
        {
            System.out.println(e);
        }
    }

    public void update(String table, String[] inputs)
    {
        String[] cols = TABLES.get(table);
        
        String[] setCols = Arrays.copyOfRange(cols,1,cols.length);
        String set = String.join(" = ?, ", setCols) + " = ?";

        String sql = "UPDATE " + table + " SET " + set + " WHERE " + cols[0] + " = ?";

        try{
            Connection conn = Database.getConnection();
            PreparedStatement stmnt = conn.prepareStatement(sql);

            for(int i=1;i<inputs.length;i++)
            {
                stmnt.setString(i, inputs[i]);
            }
            stmnt.setString(inputs.length,inputs[0]);
            stmnt.executeUpdate();
        } catch (Exception e)
        {
            System.out.println(e);
        }
    }

    public void delete(String table, int id)
    {
        String sql = "DELETE FROM " + table + " WHERE " + TABLES.get(table)[0] +" = ?";

        try{
            Connection conn = Database.getConnection();
            PreparedStatement stmnt = conn.prepareStatement(sql);
            stmnt.setInt(1,id);
            stmnt.executeUpdate();

        } catch (Exception e)
        {
            System.out.println(e);
        }
    }
    
    public void messageWindow(String msg)
    {
        JOptionPane.showMessageDialog(null, msg);
    }
}
