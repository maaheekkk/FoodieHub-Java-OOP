public class CashPayment implements Payment {
    @Override
    public boolean pay(double amount) {
        System.out.println("\\nCash on delivery selected.");
        System.out.printf("Please pay Rs. %.2f when your order arrives.%n", amount);
        return true;
    }
}
