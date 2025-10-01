interface PaymentProcessor {
    void processPayment(double amount);
}

class CheckoutService implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment of $" + amount);
    }
}

abstract class PaymentDecorator implements PaymentProcessor {
    protected PaymentProcessor wrapped;
    public PaymentDecorator(PaymentProcessor wrapped) {
        this.wrapped = wrapped;
    }
    public void processPayment(double amount) {
        wrapped.processPayment(amount);
    }
}

class LoggingDecorator extends PaymentDecorator {
    public LoggingDecorator(PaymentProcessor wrapped) { super(wrapped); }
    @Override
    public void processPayment(double amount) {
        System.out.println("[LOG] Payment request for $" + amount);
        super.processPayment(amount);
    }
}

class MonitoringDecorator extends PaymentDecorator {
    public MonitoringDecorator(PaymentProcessor wrapped) { super(wrapped); }
    @Override
    public void processPayment(double amount) {
        long start = System.currentTimeMillis();
        super.processPayment(amount);
        long end = System.currentTimeMillis();
        System.out.println("[MONITOR] Payment took " + (end - start) + " ms");
    }
}

public class DecoratorDemo {
    public static void main(String[] args) {
        PaymentProcessor checkout = new CheckoutService();

        checkout = new LoggingDecorator(checkout);
        checkout = new MonitoringDecorator(checkout);

        checkout.processPayment(150.00);
    }
}
