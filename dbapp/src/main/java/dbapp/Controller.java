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

    // SQL table name
    private static final Map<String, String> SQL_TABLE_NAMES = Map.of(
            "bookings", "Bookings",
            "employees", "Employees",
            "members", "Members",
            "rental", "Rental",
            "venues", "Venues"
    );

    // Reference to the GUI
    private final Gui gui;

    // Initialize selected table
    private String activeTable = "bookings";

    // Constructor
    public Controller(Gui gui){
        this.gui = gui;

        gui.getAddButton().addActionListener(this);
        gui.getUpdateButton().addActionListener(this);
        gui.getDeleteButton().addActionListener(this);

        // connect navigation buttons to the controller
        for(JButton button : gui.getTableButtons()){
            String table = button.getText().toLowerCase(Locale.ROOT);

            button.setActionCommand("table_" + table);
            button.addActionListener(this);
        }

        setCrudActionCommands();
        updateTableButtons();
        loadTable(activeTable);
    }

    private void setCrudActionCommands(){
        gui.getAddButton().setActionCommand(activeTable + "_add");
        gui.getUpdateButton().setActionCommand(activeTable + "_update");
        gui.getDeleteButton().setActionCommand(activeTable + "_delete");
    }

    private void updateTableButtons()
    {
        for(JButton b: gui.getTableButtons())
        {
            b.setEnabled(!b.getText().equalsIgnoreCase(activeTable));
        }
    }

    // Button Listeners
    @Override 
    public void actionPerformed(ActionEvent e)
    {
        String actionCmd = e.getActionCommand();

        if(actionCmd.startsWith("table")){

            String selectedTable = actionCmd.substring(6);

            if(TABLES.containsKey(selectedTable)){
                activeTable = selectedTable;

                setCrudActionCommands();
                updateTableButtons();
                loadTable(activeTable);
            }

            return;
        }

        //CRUD buttons
        int separator = actionCmd.lastIndexOf('_');

        if(separator == -1){
            return;
        }

        String table = actionCmd.substring(0,actionCmd.lastIndexOf('_'));   // "<tableName>" _ ...
        String action = actionCmd.substring(actionCmd.lastIndexOf('_')+1);  // ... _ "<action>"

        if(!TABLES.containsKey(table)){
            return;
        }
        
        switch(action)
        {
            case "add" -> {
                String[] inputs = InputWindow.askInput(table,TABLES.get(table));

                if(inputs != null) {
                    add(table, inputs);
                }
            }
            case "update" -> {
                String[] inputs = InputWindow.askUpdate(table,TABLES.get(table));

                if(inputs != null) {
                    update(table,inputs);
                }
            }
            case "delete" -> {
                int id = InputWindow.askDelete(TABLES.get(table)[0]);

                if(id >= 0){
                    if(!checkId(table,String.valueOf(id)))
                    {
                        messageWindow("No matching record found.");
                        return;
                    }
                    int confirm = JOptionPane.showConfirmDialog(gui,
                            "Are you sure you want to delete this record?",
                            "Confirm Delete",
                            JOptionPane.YES_NO_OPTION);

                    if(confirm == JOptionPane.YES_OPTION){
                        delete(table, id);
                    }
                }
            }
        }
    }

    // Retrieve and display records
    public void loadTable(String table){

        String sql = "SELECT * FROM " + SQL_TABLE_NAMES.get(table);

        try{
            Connection conn = Database.getConnection();
            Statement stmnt = conn.createStatement();
            ResultSet resultSet = stmnt.executeQuery(sql);

            ResultSetMetaData metaData = resultSet.getMetaData();

            int columnCount = metaData.getColumnCount();

            String[] columns = new String[columnCount];

            for(int i = 0; i < columnCount; i++){
                columns[i] = metaData.getColumnLabel(i + 1);
            }

            List<Object[]> rows = new ArrayList<>();

            while(resultSet.next()){

                Object[] row = new Object[columnCount];

                for(int i = 0; i < columnCount; i++){
                    row[i] = resultSet.getObject(i + 1);
                }

                rows.add(row);
            }

            gui.displayTable(columns, rows.toArray(new Object[0][]));

        } catch(SQLException e){
            messageWindow("Unable to load " + table + ":\n" + e.getMessage());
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

            loadTable(table);
            messageWindow("Record added successfully!");

        } catch (SQLException e)
        {
            messageWindow("Unable to add record:\n" + e.getMessage());
        }
    }

    public void update(String table, String[] inputs)
    {
        String[] cols = TABLES.get(table);
        
        String[] setCols = Arrays.copyOfRange(cols,1,cols.length);
        String set = String.join(" = ?, ", setCols) + " = ?";

        String sql = "UPDATE " + SQL_TABLE_NAMES.get(table) + " SET " + set + " WHERE " + cols[0] + " = ?";

        try{
            Connection conn = Database.getConnection();
            PreparedStatement stmnt = conn.prepareStatement(sql);

            for(int i=1;i<inputs.length;i++)
            {
                stmnt.setString(i, inputs[i]);
            }
            stmnt.setString(inputs.length,inputs[0]);
            int affectedRows = stmnt.executeUpdate();

            loadTable(table);

            if(affectedRows > 0){
                messageWindow("Record updated successfully!");
            } else{
                messageWindow("No matching record found.");
            }

        } catch (SQLException e)
        {
            messageWindow("Unable to update record:\n" + e.getMessage());
        }
    }

    public void delete(String table, int id)
    {
        String sql = "DELETE FROM " + SQL_TABLE_NAMES.get(table) + " WHERE " + TABLES.get(table)[0] +" = ?";

        try{
            Connection conn = Database.getConnection();
            PreparedStatement stmnt = conn.prepareStatement(sql);
            stmnt.setInt(1,id);
            int affectedRows = stmnt.executeUpdate();

            loadTable(table);

            if(affectedRows > 0){
                messageWindow("Record deleted successfully!");
            } else {
                messageWindow("No matching record found.");
            }

        } catch (SQLException e)
        {
            messageWindow("Unable to delete record:\n" + e.getMessage());
        }
    }

    public static boolean checkId(String table, String id)
    {
        String sql = "SELECT 1 FROM " + SQL_TABLE_NAMES.get(table) + " WHERE " + TABLES.get(table)[0] + " = ?";

        try(Connection conn = Database.getConnection();
            PreparedStatement stmnt = conn.prepareStatement(sql))
        {
            stmnt.setString(1, id);
            return stmnt.executeQuery().next();
        } catch (SQLException e)
        {
            return true;
        }
    } 
    
    public void messageWindow(String msg)
    {
        JOptionPane.showMessageDialog(gui, msg);
    }
}
