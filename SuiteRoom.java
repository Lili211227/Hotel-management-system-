package hotelresevationsystem;

public class SuiteRoom extends Room {
    private static final double PricePerNight = 5000.00;

    public SuiteRoom(int RoomNumber, boolean isAvailable) { super(RoomNumber, isAvailable); }

    @Override
    public double CalculatePricePerNight() { return PricePerNight; }

    @Override
    public String getRoomtype() { return "Suite Room"; }
}
