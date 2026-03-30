// Cryptocurrency Payment implementation
public class CryptoPayment extends Payment {
    private String walletAddress;

    // Constructor
    public CryptoPayment(double amount, String walletAddress) {
        super(amount);
        this.walletAddress = walletAddress;
    }

    // Getter
    public String getWalletAddress() {
        return walletAddress;
    }

    // Setter
    public void setWalletAddress(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    // Override processPayment method
    @Override
    public void processPayment() {
        System.out.println("================================");
        System.out.println("CRYPTOCURRENCY PAYMENT");
        System.out.println("================================");
        System.out.println("Amount: $" + amount);
        System.out.println("Wallet Address: " + walletAddress);
        System.out.println("Status: Payment Processed via Blockchain!");
        System.out.println("Confirmation: 3/3 blocks confirmed");
        System.out.println("Gas Fee: $" + (amount * 0.001));
        System.out.println("================================\n");
    }
}
