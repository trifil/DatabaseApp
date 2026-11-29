package dbapp;
import dbapp.Database;
import java.sql.*;
import java.io.*;
import javax.swing.*;
import java.awt.event.*;

public class Controller implements ActionListener{
    // Button Listeners
    @Override 
    public void actionPerformed(ActionEvent e)
    {
        String actionCmd = e.getActionCommand();
        String table = actionCmd.substring(0,actionCmd.lastIndexOf('_'));   // "<tableName>" _ ...
        String action = actionCmd.substring(actionCmd.lastIndexOf('_')+1);  // ... _ "<action>"

        switch(action)
        {
            case "add" -> add(table);
            case "update" -> update(table);
            case "delete" -> delete(table);
        }
    }

    public void add(String table)
    {

    }

    public void update(String table)
    {

    }

    public void delete(String table)
    {

    }
    
    public void messageWindow(String msg)
    {
        JOptionPane.showMessageDialog(null, msg);
    }
}
