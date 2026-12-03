
import java.util.ArrayList;
import java.util.List;

public class RoomManager {

    private ArrayList<RoomInfo> rooms = new ArrayList<>();

    public RoomManager() {

        // Standard Rooms
        rooms.add(new StandardRoom("101", 1500, true, 2));
        rooms.add(new StandardRoom("102", 2000, false, 1));
        rooms.add(new StandardRoom("103", 1800, true, 2));
        rooms.add(new StandardRoom("104", 2500, true, 3));

        // Deluxe Rooms
        rooms.add(new DeluxeRoom("201", 3000, true, true));
        rooms.add(new DeluxeRoom("202", 3500, false, true));
        rooms.add(new DeluxeRoom("203", 2800, true, false));
        rooms.add(new DeluxeRoom("204", 4000, false, true));
    }

    public List<RoomInfo> getRooms() {
        return rooms;
    }

    public void addRoom(RoomInfo room) {
        rooms.add(room);
    }
}
