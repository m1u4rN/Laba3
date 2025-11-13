public abstract class RoomBase {
    protected final int number;
    protected final RoomType type;
    protected final double basePricePerNight;
    protected final DiscountStrategy discountStrategy;

    protected RoomBase(int number,
                       RoomType type,
                       double basePricePerNight,
                       DiscountStrategy discountStrategy) {

        if (number <= 0) {
            throw new IllegalArgumentException("Номер комнаты должен быть > 0");
        }
        if (type == null) {
            throw new IllegalArgumentException("Тип номера не указан");
        }
        if (basePricePerNight <= 0) {
            throw new IllegalArgumentException("Цена за ночь должна быть > 0");
        }
        if (discountStrategy == null) {
            throw new IllegalArgumentException("Стратегия скидки не указана");
        }

        this.number = number;
        this.type = type;
        this.basePricePerNight = basePricePerNight;
        this.discountStrategy = discountStrategy;
    }

    public int getNumber() {
        return number;
    }

    public RoomType getType() {
        return type;
    }

    public double getBasePricePerNight() {
        return basePricePerNight;
    }

    public DiscountStrategy getDiscountStrategy() {
        return discountStrategy;
    }

    public double getFinalPricePerNight() {
        return discountStrategy.apply(basePricePerNight);
    }

    public String getDiscountName() {
        return discountStrategy.getName();
    }

    public abstract String getKindName();
}
