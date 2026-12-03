public abstract class Room implements RoomInfo{

    private String roomNumber;
    private double pricePerNight;
    private boolean available;

    public Room(String roomNumber, double pricePerNight, boolean available){
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
        this.available = available;
    }
    @Override
    public final String getRoomNumber(){
        return roomNumber;
    }

    public double getPricePerNight(){
        return pricePerNight;
    }

    public boolean isAvailable(){
        return available;
    }

    public void setAvailable(boolean available){
        this.available = available;
    }

    @Override
    public abstract String getRoomDetails();
}