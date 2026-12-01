public interface OrderOperations {
    Order placeOrder(Customer customer, Cart cart, String restaurantName, PaymentMode paymentMode);
    boolean cancelOrder(int orderId, int customerId);
    void displayOrderHistory(int customerId);
}
