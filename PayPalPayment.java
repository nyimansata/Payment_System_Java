// PayPal Payment implementation
public class PayPalPayment extends Payment {
    private String email;

    // Constructor
    public PayPalPayment(double amount, String email) {
        super(amount);
        this.email = email;
    }

    // Getter
    public String getEmail() {
        return email;
    }

    // Setter
    public void setEmail(String email) {
        this.email = email;
    }

    // Override processPayment method
    @Override
    public void processPayment() {
        System.out.println("================================");
        System.out.println("PAYPAL PAYMENT");
        System.out.println("================================");
        System.out.println("Amount: $" + amount);
        System.out.println("PayPal Account: " + email);
        System.out.println("Status: Payment Processed via PayPal!");
        System.out.println("Transaction ID: PP-" + System.nanoTime() % 1000000);
        System.out.println("================================\n");
    }
}
