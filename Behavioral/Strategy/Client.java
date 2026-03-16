package Behavioral.Strategy;

class StrategyMain {
    public static void main(String[] args) {
        OrderService order1 = new OrderService(
                new SeasonalDiscount(), new IndiaTax(), new CardPayment());
        order1.placeOrder(1000);
        OrderService order2 = new OrderService(
                new SeasonalDiscount(), new IndiaTax(), new UPIpayment());
        order2.placeOrder(1000);
    }
}
