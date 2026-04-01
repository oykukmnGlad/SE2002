public interface DiscountStrategy {
    double applyDiscount(double price);
}

public class StudentDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price * 0.8;
    }
}

public class VIPDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price * 0.7;
    }
}

public class DiscountManager {
    public double processDiscount(double price, DiscountStrategy strategy) {
        return strategy.applyDiscount(price);
    }
}
