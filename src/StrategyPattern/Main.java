package StrategyPattern;

public class Main {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext(new UpiPayment());
        context.makePayment(1000);

        context.setPaymentStrategy(new CreditCardPayment());
        context.makePayment(2000);

        context.setPaymentStrategy(new PayPalPayment());
        context.makePayment(3000);
    }
}
