//package dbapp;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Gui extends JFrame {

    // instance variables
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton[] tableButtons;

    private JTable table;
    private DefaultTableModel model;

    // Constructor
    public Gui() {
		// title and dimensions
        setTitle("Venue Management System");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // top panel
        JPanel navigation = new JPanel();
        navigation.setLayout(new FlowLayout(FlowLayout.CENTER));

       String[] tableNames = {
			"Bookings",
			"Employees",
			"Members",
			"Rental",
			"Venues"
		};

        tableButtons = new JButton[tableNames.length];

        for (int i = 0; i < tableNames.length; i++) {
            tableButtons[i] = new JButton(tableNames[i]);
            navigation.add(tableButtons[i]);
        }

        add(navigation, BorderLayout.NORTH);

        // create table panel

        String[] columns = {
			"booking_ID",
			"member_ID",
			"venue_ID",
			"employee_ID",
			"booking_date",
			"start_time",
			"end_time"
		};

		Object[][] data = {};

        model = new DefaultTableModel(data, columns) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
        table = new JTable(model);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		
        table.setRowHeight(40);
        table.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setVerticalScrollBarPolicy(
			JScrollPane.VERTICAL_SCROLLBAR_ALWAYS
		);

		scrollPane.setHorizontalScrollBarPolicy(
			JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
		);

		table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
		
        add(scrollPane, BorderLayout.CENTER);

        // bottom panel
        JPanel actionPanel = new JPanel();
        actionPanel.setLayout(
            new FlowLayout(FlowLayout.CENTER, 15, 10)
        );

        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");

        addButton.setPreferredSize(new Dimension(100, 35));
        updateButton.setPreferredSize(new Dimension(100, 35));
        deleteButton.setPreferredSize(new Dimension(100, 35));

        actionPanel.add(addButton);
        actionPanel.add(updateButton);
        actionPanel.add(deleteButton);

        add(actionPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
	
	public void displayTable(String[] columns, Object[][] data) {
		model.setDataVector(data, columns);
	}
    // getters
    public JButton getAddButton() {
        return addButton;
    }

    public JButton getUpdateButton() {
        return updateButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public JButton[] getTableButtons() {
        return tableButtons;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getModel() {
        return model;
    }

    // temp main for test
	/*
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Gui());
    }*/
	
}
