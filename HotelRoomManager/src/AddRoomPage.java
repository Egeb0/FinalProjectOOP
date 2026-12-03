
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class AddRoomPage extends JPanel {

    private RoomManager roomManager;

    public AddRoomPage(RoomManager roomManager, Runnable onBack) {

        this.roomManager = roomManager;

        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(0, 2, 10, 10));

        JLabel title = new JLabel("Add Room / Update Availability");

        JLabel typeLabel = new JLabel("Room Type:");
        JComboBox<String> typeBox = new JComboBox<>(
                new String[]{"Standard Room", "Deluxe Room"}
        );

        JLabel numberLabel = new JLabel("Room Number:");
        JTextField numberField = new JTextField(10);

        JLabel priceLabel = new JLabel("Price per Night:");
        JTextField priceField = new JTextField(10);

        JLabel availableLabel = new JLabel("Available:");
        JComboBox<String> availableBox = new JComboBox<>(
                new String[]{"Yes", "No"}
        );

        JLabel specialLabel = new JLabel("Number of Beds:");
        JTextField specialField = new JTextField(10);

        JComboBox<String> seaViewBox = new JComboBox<>(
                new String[]{"Yes", "No"}
        );

        seaViewBox.setVisible(false);

        JPanel specialPanel = new JPanel(new BorderLayout());
        specialPanel.add(specialField, BorderLayout.CENTER);
        specialPanel.add(seaViewBox, BorderLayout.SOUTH);

        JButton saveButton = new JButton("Add Room");
        JButton updateButton = new JButton("Update Availability");
        JButton backButton = new JButton("Back");

        // Saved Rooms display
        JTextArea roomListArea = new JTextArea(10, 55);
        roomListArea.setEditable(false);
        roomListArea.setLineWrap(true);
        roomListArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(roomListArea);

        refreshRoomList(roomListArea);

        // Change input depending on room type
        typeBox.addActionListener(e -> {
            if (typeBox.getSelectedItem().equals("Standard Room")) {
                specialLabel.setText("Number of Beds:");
                specialField.setVisible(true);
                seaViewBox.setVisible(false);
            } else {
                specialLabel.setText("Sea View:");
                specialField.setVisible(false);
                seaViewBox.setVisible(true);
            }

            specialField.setText("");
            specialPanel.revalidate();
            specialPanel.repaint();
        });

        // Input fields
        inputPanel.add(title);
        inputPanel.add(new JLabel(""));

        inputPanel.add(typeLabel);
        inputPanel.add(typeBox);

        inputPanel.add(numberLabel);
        inputPanel.add(numberField);

        inputPanel.add(priceLabel);
        inputPanel.add(priceField);

        inputPanel.add(availableLabel);
        inputPanel.add(availableBox);

        inputPanel.add(specialLabel);
        inputPanel.add(specialPanel);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(backButton);

        // Saved Rooms section
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.add(
                new JLabel("Saved Rooms:"),
                BorderLayout.NORTH
        );
        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.CENTER);

        // ADD NEW ROOM
        saveButton.addActionListener(e -> {
            try {
                String roomNumber = numberField.getText().trim();

                double price = Double.parseDouble(
                        priceField.getText().trim()
                );

                boolean available =
                        availableBox.getSelectedItem().equals("Yes");

                if (roomNumber.isEmpty()
                        || !Double.isFinite(price)
                        || price <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "Please enter valid room information.");
                    return;
                }

                // Check duplicate room numbers
                for (RoomInfo room : roomManager.getRooms()) {
                    if (room.getRoomNumber().equals(roomNumber)) {
                        JOptionPane.showMessageDialog(this,
                                "This room number already exists.");
                        return;
                    }
                }

                RoomInfo newRoom;

                if (typeBox.getSelectedItem().equals("Standard Room")) {

                    int beds = Integer.parseInt(
                            specialField.getText().trim()
                    );

                    if (beds <= 0) {
                        JOptionPane.showMessageDialog(this,
                                "Number of beds must be greater than zero.");
                        return;
                    }

                    newRoom = new StandardRoom(
                            roomNumber, price, available, beds
                    );

                } else {

                    boolean seaView =
                            seaViewBox.getSelectedItem().equals("Yes");

                    newRoom = new DeluxeRoom(
                            roomNumber, price, available, seaView
                    );
                }

                roomManager.addRoom(newRoom);
                refreshRoomList(roomListArea);

                JOptionPane.showMessageDialog(this,
                        "Room added successfully!");

                numberField.setText("");
                priceField.setText("");
                specialField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid numbers.");
            }
        });

        // UPDATE ROOM AVAILABILITY
        updateButton.addActionListener(e -> {

            String roomNumber = numberField.getText().trim();

            if (roomNumber.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a room number.");
                return;
            }

            boolean newAvailability =
                    availableBox.getSelectedItem().equals("Yes");

            boolean found = false;

            for (RoomInfo room : roomManager.getRooms()) {

                if (room.getRoomNumber().equals(roomNumber)) {

                    Room r = (Room) room;
                    r.setAvailable(newAvailability);

                    found = true;

                    JOptionPane.showMessageDialog(this,
                            "Room availability updated successfully!");
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this,
                        "Room number not found.");
                return;
            }

            refreshRoomList(roomListArea);
            numberField.setText("");
        });

        backButton.addActionListener(e -> onBack.run());
    }

    // REFRESH ROOM LIST
    private void refreshRoomList(JTextArea roomListArea) {
        roomListArea.setText("");

        for (RoomInfo room : roomManager.getRooms()) {
            roomListArea.append(formatRoomDetails(room) + "\n");
        }
    }

    // FORMAT ROOM INFORMATION
    private String formatRoomDetails(RoomInfo room) {

        Room r = (Room) room;

        String status = r.isAvailable()
                ? "Available" : "Unavailable";

        String details = "Room: " + room.getRoomNumber()
                + ", Price: " + r.getPricePerNight()
                + ", Status: " + status;

        if (room instanceof StandardRoom) {

            StandardRoom standard = (StandardRoom) room;

            return "Standard Room | " + details
                    + ", Beds: " + standard.getNumberOfBeds();

        } else if (room instanceof DeluxeRoom) {

            DeluxeRoom deluxe = (DeluxeRoom) room;

            String seaView = deluxe.hasSeaView()
                    ? "Yes" : "No";

            return "Deluxe Room | " + details
                    + ", Sea View: " + seaView;
        }

        return details;
    }
}
