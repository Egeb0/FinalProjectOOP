
import javax.swing.*;
import java.awt.BorderLayout;

public class HotelRoomManagementSystem extends JFrame {

    private RoomManager roomManager = new RoomManager();

    // Constructor
    public HotelRoomManagementSystem() {

        setTitle("Phuket Hotel Room Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        showMainPage();
    }

    // MAIN PAGE
    private void showMainPage() {
        MainPage mainPage = new MainPage(
                () -> showAddRoomPage(),
                () -> showSearchPage()
        );

        setPage(mainPage);
    }

    // ADD ROOM PAGE
    private void showAddRoomPage() {
        AddRoomPage addRoomPage = new AddRoomPage(
                roomManager,
                () -> showMainPage()
        );

        setPage(addRoomPage);
    }

    // SEARCH ROOM PAGE
    private void showSearchPage() {
        SearchRoomPage searchRoomPage = new SearchRoomPage(
                roomManager,
                () -> showMainPage()
        );

        setPage(searchRoomPage);
    }

    // CHANGE GUI PAGE
    private void setPage(JPanel page) {
        getContentPane().removeAll();
        add(page, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            HotelRoomManagementSystem window =
                    new HotelRoomManagementSystem();

            window.setVisible(true);
        });
    }
}
