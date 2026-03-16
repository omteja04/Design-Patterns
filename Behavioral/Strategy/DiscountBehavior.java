package Behavioral.Strategy;

interface DiscountStrategy {
    double applyDiscount(double price);
}

class NoDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double price) {
        return price;
    }
}

class SeasonalDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double price) {
        return price * 0.8;
    }
}

class CouponDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double price) {
        return price - 200;
    }
}
