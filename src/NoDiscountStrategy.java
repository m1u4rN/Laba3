public class NoDiscountStrategy implements DiscountStrategy {

    @Override
    public double apply(double basePricePerNight) {
        return basePricePerNight;
    }

    @Override
    public String getName() {
        return "Без скидки";
    }
}
