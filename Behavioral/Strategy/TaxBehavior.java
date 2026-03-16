package Behavioral.Strategy;

interface TaxStrategy {
    double applyTax(double price);
}

class IndiaTax implements TaxStrategy {
    @Override
    public double applyTax(double price) {
        return price * 1.18;
    }
}

class USTax implements TaxStrategy {
    @Override
    public double applyTax(double price) {
        return price * 1.07;
    }
}