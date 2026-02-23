public class SingleRoomPricing implements RoomPricing {
    public int getRoomType() {
        return LegacyRoomTypes.SINGLE;
    }

    public double getBasePrice() {
        return 14000.0;
    }
}
