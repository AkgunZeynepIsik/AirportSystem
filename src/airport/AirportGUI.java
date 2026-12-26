package airport;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AirportGUI extends JFrame {

    //Colors
    static final Color DARK = new Color(54, 74, 60);
    static final Color FOREST = new Color(70, 106, 70);
    static final Color TEAL = new Color(40, 108, 88);
    static final Color SAGE = new Color(114, 132, 95);
    static final Color KHAKI = new Color(124, 122, 96);
    static final Color BROWN = new Color(83, 80, 68);
    static final Color BACKGROUND = new Color(232, 236, 224);
    private static final Font FONT = new Font("Segoe UI", Font.PLAIN, 14);

    private PassengerList passengers = new PassengerList();
    private SeatPanel seatPanel = new SeatPanel(passengers);

    private JTextField idField = new JTextField();
    private JTextField nameField = new JTextField();
    private JTextField flightField = new JTextField();
    private JComboBox<String> classBox = new JComboBox<>(new String[]{"Economy", "Business", "First"});
    private JTextField groupField = new JTextField();

    private DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Name", "Flight", "Class", "Group"}, 0);
    private JTable table = new JTable(model);

    public AirportGUI() {
        setTitle("Airport Management System");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("Airport Management System");
        title.setFont(FONT.deriveFont(Font.BOLD, 22f));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(DARK);
        title.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JPanel form = new JPanel(new GridLayout(2, 5, 10, 4));
        form.setOpaque(false);
        for (String text : new String[]{"ID", "Name", "Flight", "Class", "Group (A/B/C)"}) {
            JLabel label = new JLabel(text);
            label.setFont(FONT.deriveFont(Font.BOLD));
            label.setForeground(DARK);
            form.add(label);
        }
        for (JComponent field : new JComponent[]{idField, nameField, flightField, classBox, groupField}) {
            field.setFont(FONT);
            form.add(field);
        }

        table.setFont(FONT);
        table.setRowHeight(30);
        table.setShowVerticalLines(false);
        table.setSelectionBackground(SAGE);
        table.setSelectionForeground(Color.WHITE);
        table.getTableHeader().setFont(FONT.deriveFont(Font.BOLD));
        table.getTableHeader().setBackground(FOREST);
        table.getTableHeader().setForeground(Color.WHITE);

        JButton addButton = createButton("Add Passenger", TEAL);
        JButton removeButton = createButton("Remove by ID", BROWN);
        addButton.addActionListener(e -> addPassenger());
        removeButton.addActionListener(e -> removePassenger());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setOpaque(false);
        buttons.add(removeButton);
        buttons.add(addButton);

        JPanel content = new JPanel(new BorderLayout(0, 15));
        content.setBackground(BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        content.add(form, BorderLayout.NORTH);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(FONT.deriveFont(Font.BOLD));
        tabs.setBackground(KHAKI);
        tabs.setForeground(Color.WHITE);
        tabs.addTab("Passengers", content);
        tabs.addTab("Seats", seatPanel);

        add(title, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(FONT.deriveFont(Font.BOLD));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        return button;
    }

    private void addPassenger() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String group = groupField.getText().trim().toUpperCase();
            String name = nameField.getText().trim();
            String flight = flightField.getText().trim().toUpperCase();
            String ticketClass = (String) classBox.getSelectedItem();

            if (!group.equals("A") && !group.equals("B") && !group.equals("C")) {
                JOptionPane.showMessageDialog(this, "Group must be A, B or C.");
                return;
            }
            if (passengers.findPassenger(id) != null) {
                JOptionPane.showMessageDialog(this, "This ID already exists.");
                return;
            }
            passengers.addPassenger(new Passenger(id, name, flight, ticketClass, group.charAt(0)));
            model.addRow(new Object[]{id, name, flight, ticketClass, group});
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID must be a number.");
        }
    }

    private void removePassenger() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            if (!passengers.removePassenger(id)) {
                JOptionPane.showMessageDialog(this, "Passenger not found.");
                return;
            }
            seatPanel.releaseSeat(id);
            for (int i = 0; i < model.getRowCount(); i++) {
                if ((int) model.getValueAt(i, 0) == id) {
                    model.removeRow(i);
                    break;
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a numeric ID.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AirportGUI().setVisible(true));
    }
}