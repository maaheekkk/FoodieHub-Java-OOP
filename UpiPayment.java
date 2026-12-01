public class UpiPayment implements Payment {
    private final String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("\\nProcessing simulated UPI payment...");
        System.out.println("UPI ID: " + upiId);
        System.out.printf("Payment successful: Rs. %.2f%n", amount);
        return true;
    }
}
