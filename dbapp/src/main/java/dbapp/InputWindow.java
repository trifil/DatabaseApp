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
        return inputs;
    }

    public static String[] askUpdate(String table, String[] cols)
    {
        String id = JOptionPane.showInputDialog("Which "+ cols[0] + " do you want to edit? ");
        if(id == null)
        {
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
}
