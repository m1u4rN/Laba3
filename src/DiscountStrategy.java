public interface DiscountStrategy {
    double apply(double basePricePerNight);
    String getName();
}
