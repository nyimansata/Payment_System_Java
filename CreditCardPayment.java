// Credit Card Payment implementation
public class CreditCardPayment extends Payment {
    private String cardNumber;
    private String cardHolder;

    // Constructor
    public CreditCardPayment(double amount, String cardNumber, String cardHolder) {
        super(amount);
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    // Getters
    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolder() {
        return cardHolder;
    }

    // Setters
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setCardHolder(String cardHolder) {
        this.cardHolder = cardHolder;
    }

    // Override processPayment method
    @Override
    public void processPayment() {
        System.out.println("================================");
        System.out.println("CREDIT CARD PAYMENT");
        System.out.println("================================");
        System.out.println("Amount: $" + amount);
        System.out.println("Card Holder: " + cardHolder);
        System.out.println("Card Number: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Status: Payment Processed Successfully!");
        System.out.println("================================\n");
    }
}
