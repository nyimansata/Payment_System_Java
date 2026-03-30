import java.util.ArrayList;

// Main class to demonstrate the payment processing system
public class PaymentSystem {
    public static void main(String[] args) {
        // Create an ArrayList to store different payment types
        ArrayList<Payment> payments = new ArrayList<>();

        // Create different payment objects
        Payment p1 = new CreditCardPayment(150.00, "1234567890123456", "John Smith");
        Payment p2 = new PayPalPayment(75.50, "customer@paypal.com");
        Payment p3 = new CryptoPayment(200.00, "1A1z7agoat4k11Sghw5q21XQWEFxs3XdGH");

        // Add all payments to the ArrayList
        payments.add(p1);
        payments.add(p2);
        payments.add(p3);

        // Process all payments using a loop with polymorphism
        System.out.println("\n========== PAYMENT PROCESSING SYSTEM ==========\n");
        for (Payment payment : payments) {
            payment.processPayment();
        }

        // Calculate total amount
        double totalAmount = 0;
        for (Payment payment : payments) {
            totalAmount += payment.getAmount();
        }

        System.out.println("========== SUMMARY ==========");
        System.out.println("Total Payments Processed: " + payments.size());
        System.out.println("Total Amount: $" + totalAmount);
        System.out.println("=============================\n");
    }
}
