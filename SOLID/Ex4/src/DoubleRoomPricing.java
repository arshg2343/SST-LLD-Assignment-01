public class DoubleRoomPricing implements RoomPricing {
    public int getRoomType() {
        return LegacyRoomTypes.DOUBLE;
    }

    public double getBasePrice() {
        return 15000.0;
    }
}
