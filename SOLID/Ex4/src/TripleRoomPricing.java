public class TripleRoomPricing implements RoomPricing {
    public int getRoomType() {
        return LegacyRoomTypes.TRIPLE;
    }

    public double getBasePrice() {
        return 12000.0;
    }
}
