
import javax.swing.*;
import java.awt.*;

public class MainPage extends JPanel {

    public MainPage(Runnable onAddRoom, Runnable onSearchRoom) {

        setLayout(new GridBagLayout());
        setBackground(new Color(245, 247, 250));

        // Main content
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(new Color(245, 247, 250));

        // Title
        JLabel title = new JLabel("Phuket Hotel Room Management System");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setAlignmentX(CENTER_ALIGNMENT);

        // Description
        JLabel description = new JLabel(
                "Manage your hotel rooms easily"
        );
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(Color.DARK_GRAY);
        description.setAlignmentX(CENTER_ALIGNMENT);

        // Buttons
        JButton addButton = new JButton("Add Room");
        JButton searchButton = new JButton("Search Room");

        addButton.setFont(new Font("Arial", Font.BOLD, 16));
        searchButton.setFont(new Font("Arial", Font.BOLD, 16));

        addButton.setMaximumSize(new Dimension(240, 45));
        searchButton.setMaximumSize(new Dimension(240, 45));

        addButton.setAlignmentX(CENTER_ALIGNMENT);
        searchButton.setAlignmentX(CENTER_ALIGNMENT);

        // Button actions
        addButton.addActionListener(e -> onAddRoom.run());
        searchButton.addActionListener(e -> onSearchRoom.run());

        // Add components
        centerPanel.add(title);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(description);
        centerPanel.add(Box.createVerticalStrut(35));
        centerPanel.add(addButton);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(searchButton);

        add(centerPanel);
    }
}
