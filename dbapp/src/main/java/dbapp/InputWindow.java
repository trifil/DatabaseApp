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
                // Creation of choices
                System.out.println(cur + ": ");
                for(int j=0; j<choices.length;j++)
                {
                    System.out.println("["+ (j+1) + "] " + choices[j]);
                }
                int choice = Integer.parseInt(sc.nextLine().trim());
                inputs[i] = choices[choice-1];
            } else {
                System.out.print(cur + ": ");
                inputs[i] = sc.nextLine().trim();
            }
        }
        return inputs;
    }

    public static String[] askUpdate(String table, String[] cols)
    {   
        System.out.print("Which "+ cols[0] + " do you want to edit? ");
        List<String> tempIn = new ArrayList<>(List.of(sc.nextLine().trim()));
        
        tempIn.addAll(Arrays.asList(askInput(table, Arrays.copyOfRange(cols,1,cols.length))));
        return tempIn.toArray(new String[0]);
    }

    public static int askDelete(String idStr)
    {
        System.out.println("Which " + idStr + " do you want to delete? ");
        return Integer.parseInt(sc.nextLine().trim());
    }
}
