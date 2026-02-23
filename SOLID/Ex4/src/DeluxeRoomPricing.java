public class DeluxeRoomPricing implements RoomPricing {
    public int getRoomType() {
        return LegacyRoomTypes.DELUXE;
    }

    public double getBasePrice() {
        return 16000.0;
    }
}
