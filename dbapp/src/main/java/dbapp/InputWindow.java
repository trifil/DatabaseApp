package dbapp;
import java.awt.FlowLayout;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class InputWindow {
    public static final Scanner sc = new Scanner(System.in); // debug

    private static Map<String,String[]> ENUM_CHOICES = new HashMap<>(Map.of(
        "membership_status", new String[]{"Active","Inactive"},
        "employment_status", new String[]{"Active","Inactive"},
        "availability_status", new String[]{"Available","Not Available"},
        "return_status", new String[]{"Returned","Pending","Lost"}
    ));

    /* Uses sout for now while theres no GUI */
    public static String[] askInput(String table, String[] cols)
    {   
        String[] inputs = new String[cols.length];
        for(int i=0; i<cols.length ; i++)
        {
            String cur = cols[i];

            if(ENUM_CHOICES.containsKey(cur))
            {
                String[] choices = ENUM_CHOICES.get(cur);
                for(int j=0; j<choices.length;j++)
                {
                    System.out.println(cur + ": ");
                    System.out.println("["+ (j+1) + "] " + choices[j]);
                }
                int choice = Integer.parseInt(sc.nextLine().trim());
                inputs[i] = choices[choice-1];
            } else {
                System.out.println(cur + ": ");
                inputs[i] = sc.nextLine().trim();
            }
        }

        return inputs;
    }
}
