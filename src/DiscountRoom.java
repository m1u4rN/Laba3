public class DiscountRoom extends RoomBase {
    private final double discountPercent;

    public DiscountRoom(int number,
                        RoomType type,
                        double basePricePerNight,
                        double discountPercent) {
        super(number, type, basePricePerNight, new PercentDiscountStrategy(discountPercent));
        this.discountPercent = discountPercent;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public String getKindName() {
        return "Номер со скидкой";
    }
}
