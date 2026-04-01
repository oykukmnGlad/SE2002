public interface PaymentStrategy {
    void pay(double amount);
}

public class BankPayment implements PaymentStrategy {
    private BankAPI api;

    public BankPayment() {
        this.api = new BankAPI();
    }

    @Override
    public void pay(double amount) {
        api.execute(amount);
    }
}
public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Processing PayPal payment for amount: " + amount);
    }
}

public class PaymentProcessor {
    
    private PaymentStrategy paymentStrategy;

    public PaymentProcessor(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }


    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void processPayment(double amount) {
        if (paymentStrategy == null) {
            System.out.println("Unsupported or unselected payment method.");
            return;
        }
        
        paymentStrategy.pay(amount);
        
        logTransaction(amount);
    }


    private void logTransaction(double amount) {
        try (FileWriter writer = new FileWriter("log.txt", true)) {
            writer.write("Paid: " + amount + "\n");
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
    }
}

class BankAPI {
    public void execute(double a) { 
        System.out.println("Transaction done."); 
    }
}