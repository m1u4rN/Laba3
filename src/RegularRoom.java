public class RegularRoom extends RoomBase {

    public RegularRoom(int number,
                       RoomType type,
                       double basePricePerNight) {
        super(number, type, basePricePerNight, new NoDiscountStrategy());
    }

    @Override
    public String getKindName() {
        return "Обычный номер";
    }
}
