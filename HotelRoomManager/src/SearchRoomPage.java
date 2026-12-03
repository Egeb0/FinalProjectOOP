
import javax.swing.*;
import java.awt.*;

public class SearchRoomPage extends JPanel {

    private RoomManager roomManager;

    public SearchRoomPage(RoomManager roomManager, Runnable onBack) {

        this.roomManager = roomManager;

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Search Room");
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel searchPanel = new JPanel(new GridLayout(0, 2, 10, 10));

        JLabel criteriaLabel = new JLabel("Search By:");

        JComboBox<String> criteriaBox = new JComboBox<>(
                new String[]{
                        "Room Number",
                        "Price per Night",
                        "Availability",
                        "Number of Beds",
                        "Sea View"
                }
        );

        JLabel valueLabel = new JLabel("Enter Value:");
        JTextField valueField = new JTextField(10);

        JButton searchButton = new JButton("Search");
        JButton backButton = new JButton("Back");

        searchPanel.add(criteriaLabel);
        searchPanel.add(criteriaBox);

        searchPanel.add(valueLabel);
        searchPanel.add(valueField);

        searchPanel.add(searchButton);
        searchPanel.add(backButton);

        JTextArea resultArea = new JTextArea(15, 40);
        resultArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultArea);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        searchButton.addActionListener(e -> {

            String criteria = (String) criteriaBox.getSelectedItem();
            String value = valueField.getText().trim();

            if (value.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a search value.");
                return;
            }

            resultArea.setText("");

            int matches = 0;

            try {

                for (RoomInfo room : roomManager.getRooms()) {

                    boolean found = false;

                    switch (criteria) {

                        case "Room Number":
                            found = room.getRoomNumber()
                                    .equalsIgnoreCase(value);
                            break;

                        case "Price per Night":
                            double price = Double.parseDouble(value);

                            if (room instanceof Room) {
                                Room r = (Room) room;
                                found = r.getPricePerNight() == price;
                            }
                            break;

                        case "Availability":
                            if (!value.equalsIgnoreCase("Yes")
                                    && !value.equalsIgnoreCase("No")) {
                                JOptionPane.showMessageDialog(this,
                                        "Please enter Yes or No.");
                                return;
                            }

                            boolean available =
                                    value.equalsIgnoreCase("Yes");

                            if (room instanceof Room) {
                                Room r = (Room) room;
                                found = r.isAvailable() == available;
                            }
                            break;

                        case "Number of Beds":
                            int beds = Integer.parseInt(value);

                            if (room instanceof StandardRoom) {
                                StandardRoom r = (StandardRoom) room;
                                found = r.getNumberOfBeds() == beds;
                            }
                            break;

                        case "Sea View":
                            if (!value.equalsIgnoreCase("Yes")
                                    && !value.equalsIgnoreCase("No")) {
                                JOptionPane.showMessageDialog(this,
                                        "Please enter Yes or No.");
                                return;
                            }

                            boolean seaView =
                                    value.equalsIgnoreCase("Yes");

                            if (room instanceof DeluxeRoom) {
                                DeluxeRoom r = (DeluxeRoom) room;
                                found = r.hasSeaView() == seaView;
                            }
                            break;
                    }

                    if (found) {
                        resultArea.append(
                                formatRoomDetails(room) + "\n"
                        );
                        matches++;
                    }
                }

                if (matches == 0) {
                    resultArea.setText("No matching rooms found.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid number.");
            }
        });

        backButton.addActionListener(e -> onBack.run());
    }

    private String formatRoomDetails(RoomInfo room) {

        Room r = (Room) room;

        String details = "Room: " + r.getRoomNumber()
                + ", Price: " + r.getPricePerNight()
                + ", Status: "
                + (r.isAvailable() ? "Available" : "Not Available");

        if (room instanceof StandardRoom) {
            StandardRoom standard = (StandardRoom) room;

            return "Standard Room | " + details
                    + ", Beds: " + standard.getNumberOfBeds();
        }

        if (room instanceof DeluxeRoom) {
            DeluxeRoom deluxe = (DeluxeRoom) room;

            return "Deluxe Room | " + details
                    + ", Sea View: "
                    + (deluxe.hasSeaView() ? "Yes" : "No");
        }

        return details;
    }
}
