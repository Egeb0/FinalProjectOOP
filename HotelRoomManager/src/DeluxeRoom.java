public class DeluxeRoom extends Room{

    private boolean seaView;

    public DeluxeRoom(String roomNumber, double pricePerNight, boolean available, boolean seaView){
        super(roomNumber, pricePerNight, available);
        this.seaView = seaView;
    }

    public boolean hasSeaView(){
        return seaView;
    }

    @Override
    public String getRoomDetails(){
        return "Deluxe Room | Room: " + getRoomNumber()
                + ", Price: " + getPricePerNight()
                + ", Available: " + isAvailable()
                + ", Sea View: " + hasSeaView();
    }
}