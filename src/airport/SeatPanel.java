package airport;

import java.awt.*;
import java.util.HashMap;
import javax.swing.*;

public class SeatPanel extends JPanel {

    private PassengerList passengers;

    //key is flight+seat (AF10-3B), value is passengerID
    private HashMap<String, Integer> seats = new HashMap<>();

    private JComboBox<String> flightBox = new JComboBox<>(new String[]{
            "AF10", "AF11", "AF13", "AF16", "AF41", "AF51", "AF81", "AF110", "AF111", "AF113", "AF151"});
    private JTextField idField = new JTextField(6);
    private JPanel grid = new JPanel(new GridLayout(10, 5, 6, 6));

    public SeatPanel(PassengerList passengers) {
        this.passengers = passengers;
        setLayout(new BorderLayout(0, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 150, 15, 150));

        JPanel top = new JPanel();
        top.add(new JLabel("Flight"));
        top.add(flightBox);
        top.add(new JLabel("Passenger ID"));
        top.add(idField);

        flightBox.addActionListener(e -> drawSeats());

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(grid), BorderLayout.CENTER);
        add(new JLabel("Light green: empty   Dark: taken   |   Rows 1-2 First, 3-4 Business, 5-10 Economy",
                SwingConstants.CENTER), BorderLayout.SOUTH);

        setBackground(AirportGUI.BACKGROUND);
        top.setOpaque(false);
        grid.setOpaque(false);

        drawSeats();
    }

    private void drawSeats() {
        grid.removeAll();
        String flight = (String) flightBox.getSelectedItem();

        for (int row = 1; row <= 10; row++) {
            // null is the aisle in the middle
            for (String letter : new String[]{"A", "B", null, "C", "D"}) {
                if (letter == null) {
                    grid.add(new JLabel(String.valueOf(row), SwingConstants.CENTER));
                    continue;
                }
                String seat = row + letter;
                int seatRow = row;
                JButton button = new JButton(seat);
                button.setOpaque(true);
                button.setBorderPainted(false);
                button.setForeground(Color.WHITE);
                button.setBackground(seats.containsKey(flight + "-" + seat)
                        ? AirportGUI.BROWN : AirportGUI.SAGE);
                button.addActionListener(e -> selectSeat(flight, seat, seatRow));
                grid.add(button);
            }
        }
        grid.revalidate();
        grid.repaint();
    }

    private void selectSeat(String flight, String seat, int row) {
        String key = flight + "-" + seat;
        if (seats.containsKey(key)) {
            Passenger owner = passengers.findPassenger(seats.get(key));
            JOptionPane.showMessageDialog(this, "Taken by " + owner.getPassengerName());
            return;
        }
        try {
            int id = Integer.parseInt(idField.getText().trim());
            Passenger p = passengers.findPassenger(id);
            String seatClass = row <= 2 ? "First" : row <= 4 ? "Business" : "Economy";

            if (p == null) {
                JOptionPane.showMessageDialog(this, "Passenger not found.");
            } else if (!p.getflightNumber().equalsIgnoreCase(flight)) {
                JOptionPane.showMessageDialog(this, "This passenger is on flight " + p.getflightNumber());
            } else if (!p.getticketClass().equalsIgnoreCase(seatClass)) {
                JOptionPane.showMessageDialog(this, "This seat is for " + seatClass + " class.");
            } else {
                seats.values().remove(id); //one seat for apassenger
                seats.put(key, id);
                drawSeats();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a passenger ID first.");
        }
    }

    public void releaseSeat(int id) {
        seats.values().remove(id);
        drawSeats();
    }
}