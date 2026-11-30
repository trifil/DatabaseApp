package dbapp;
import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.time.format.TextStyle;
import java.util.*;

public class DatePicker extends JPanel {
    private final JComboBox<Integer> year = new JComboBox<>();
    private final JComboBox<String> month = new JComboBox<>();
    private final JComboBox<Integer> day = new JComboBox<>();

    public DatePicker() {
        this(LocalDate.now());
    }

    public DatePicker(LocalDate initial) {
        super(new FlowLayout(FlowLayout.LEFT, 4, 0));

        int thisYear = LocalDate.now().getYear();
        for (int y = thisYear - 30; y <= thisYear + 10; y++) 
            year.addItem(y);
        for (int m = 1; m <= 12; m++) 
            month.addItem(java.time.Month.of(m).getDisplayName(TextStyle.SHORT, Locale.ENGLISH));

        year.setSelectedItem(initial.getYear());
        month.setSelectedIndex(initial.getMonthValue() - 1);
        refillDays(initial.getDayOfMonth());

        // re-fill the days whenever the month or year changes (e.g. Feb has fewer days)
        year.addActionListener(e -> refillDays((Integer) day.getSelectedItem()));
        month.addActionListener(e -> refillDays((Integer) day.getSelectedItem()));

        add(month);
        add(day);
        add(year);
    }

    private void refillDays(int keepDay) {
        int max = YearMonth.of((Integer) year.getSelectedItem(), month.getSelectedIndex() + 1).lengthOfMonth();
        day.removeAllItems();
        for (int d = 1; d <= max; d++) 
            day.addItem(d);
        day.setSelectedItem(Math.min(keepDay, max));
    }

    public String getDate() {
        return LocalDate.of((Integer) year.getSelectedItem(),
                            month.getSelectedIndex() + 1,
                            (Integer) day.getSelectedItem()).toString();
    }
}
