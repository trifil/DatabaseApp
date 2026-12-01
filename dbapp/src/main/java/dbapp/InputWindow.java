package dbapp;
import java.awt.GridLayout;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class InputWindow {
    private static Map<String,String[]> ENUM_CHOICES = new HashMap<>(Map.of(
        "membership_status", new String[]{"Active","Inactive"},
        "employment_status", new String[]{"Active","Inactive"},
        "availability_status", new String[]{"Available","Not Available"},
        "return_status", new String[]{"Returned","Pending","Lost"}
    ));

    private static final Set<String> DATE_COLUMNS = Set.of(
        "booking_date", "date_hired", "date_joined", "expiration_date", "start_date", "end_date"
    );

    private static final Map<String,Integer> MAX_LENGTH = Map.of(
        "first_name", 20, "last_name", 20, "department", 20, "contact_num", 15,
        "venue_name", 30, "sport_type", 20, "equipment_type", 20
    );

    public static String[] askInput(String table, String[] cols)
    {
        JPanel panel = new JPanel(new GridLayout(0,2));
        JComponent[] fields = new JComponent[cols.length];

        for(int i=0; i<cols.length ; i++)
        {
            String cur = cols[i];
            panel.add(new JLabel(cur + ": "));

            if(ENUM_CHOICES.containsKey(cur))
            {
                fields[i] = new JComboBox<>(ENUM_CHOICES.get(cur));  
            } else if(DATE_COLUMNS.contains(cur))
            {
                fields[i] = new DatePicker();
            }
            else {
                fields[i] = new JTextField(15);
            }
            panel.add(fields[i]);
        }
        
        while (true) 
        { 
            int result = JOptionPane.showConfirmDialog(null, panel, table, JOptionPane.OK_CANCEL_OPTION);
            if(result != JOptionPane.OK_OPTION)
            {
                return null;
            }

            String[] inputs = new String[cols.length];
            for(int i=0; i<cols.length ; i++)
            {
                if(fields[i] instanceof JComboBox)
                {
                    inputs[i] = (String) ((JComboBox<?>) fields[i]).getSelectedItem();
                } else if (fields[i] instanceof DatePicker) 
                {
                    inputs[i] = ((DatePicker) fields[i]).getDate();
                } else {
                    inputs[i] = ((JTextField) fields[i]).getText().trim();
                }
            }

            String error = validate(cols,inputs);
            if(error == null)
                return inputs;

            JOptionPane.showMessageDialog(null, error,"Invalid Input",JOptionPane.ERROR_MESSAGE);
        }
        
    }

    public static String[] askUpdate(String table, String[] cols)
    {
        String id = JOptionPane.showInputDialog("Which "+ cols[0] + " do you want to edit? ");
        if(id == null)
        {
            return null;
        }

        if(Integer.parseInt(id.trim()) < 0)
        {
            JOptionPane.showMessageDialog(null, cols[0] + " must be a whole number greater than 0.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        if(!Controller.checkId(table, id.trim()))
        {
            JOptionPane.showMessageDialog(null, "No matching record found.");
            return null;
        }
        List<String> tempIn = new ArrayList<>(List.of(id.trim()));

        String[] newValues = askInput(table, Arrays.copyOfRange(cols,1,cols.length));
        if(newValues == null)
        {
            return null;
        }
        tempIn.addAll(Arrays.asList(newValues));
        return tempIn.toArray(new String[0]);
    }

    public static int askDelete(String idStr)
    {
        String id = JOptionPane.showInputDialog("Which " + idStr + " do you want to delete? ");
        try{
            return Integer.parseInt(id.trim());
        } catch (Exception e)
        {
            return -1;  
        }
    }

    private static String validate(String[] cols, String[] inputs)
    {
        for(int i=0; i<cols.length; i++)
        {
            String col = cols[i];
            String value = inputs[i];

            if(ENUM_CHOICES.containsKey(col) || DATE_COLUMNS.contains(col))
            {
                continue;
            }

            if(value.isEmpty())
            {
                return col + " cannot be empty.";
            }

            if(col.toLowerCase().endsWith("_id") || col.equals("capacity") || col.equals("quantity_rented"))
            {
                if(Integer.parseInt(value) < 0)
                {
                    return col + " must be a whole number.";
                }
            }

            if(MAX_LENGTH.containsKey(col) && value.length() > MAX_LENGTH.get(col))
            {
                return col + " can only be up to " + MAX_LENGTH.get(col) + " characters.";
            }
        }

        return null;
    }
}
