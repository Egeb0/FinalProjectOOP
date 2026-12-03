public class StandardRoom extends Room{

    private int numberOfBeds;

    public StandardRoom(String roomNumber, double pricePerNight, boolean available, int numberOfBeds){
        super(roomNumber, pricePerNight, available);
        this.numberOfBeds =numberOfBeds;
    }

    @Override
    public String getRoomDetails(){
    return "Standard Room | Room: " + getRoomNumber()
            + ", Price: " + getPricePerNight()
            + ", Available: " + isAvailable()
            + ", Beds: " + getNumberOfBeds();
    }

    public int getNumberOfBeds(){
        return numberOfBeds;
    }
}