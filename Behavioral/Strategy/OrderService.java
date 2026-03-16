package Behavioral.Strategy;

public class OrderService {
    private DiscountStrategy discountStrategy;
    private TaxStrategy taxStrategy;
    private PaymentStrategy paymentMethod;

    public OrderService(DiscountStrategy discountStrategy, TaxStrategy taxStrategy, PaymentStrategy paymentMethod) {
        this.discountStrategy = discountStrategy;
        this.taxStrategy = taxStrategy;
        this.paymentMethod = paymentMethod;
    }

    public void placeOrder(double basePrice) {
        double discountedPrice = discountStrategy.applyDiscount(basePrice);
        double finalPrice = taxStrategy.applyTax(discountedPrice);
        paymentMethod.pay(finalPrice);
    }
}
