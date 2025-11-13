public class PercentDiscountStrategy implements DiscountStrategy {
    private final double percent;

    public PercentDiscountStrategy(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Процент скидки должен быть в диапазоне 0..100");
        }
        this.percent = percent;
    }

    @Override
    public double apply(double basePricePerNight) {
        return basePricePerNight * (1 - percent / 100.0);
    }

    @Override
    public String getName() {
        return "Скидка " + percent + "%";
    }

    public double getPercent() {
        return percent;
    }
}
