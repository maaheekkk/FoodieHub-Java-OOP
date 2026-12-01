import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final int orderId;
    private final Customer customer;
    private final String restaurantName;
    private final ArrayList<CartItem> orderedItems;
    private final double totalAmount;
    private final PaymentMode paymentMode;
    private OrderStatus status;

    public Order(int orderId, Customer customer, Cart cart,
                 String restaurantName, PaymentMode paymentMode) {
        this.orderId = orderId;
        this.customer = customer;
        this.restaurantName = restaurantName;
        this.orderedItems = new ArrayList<>();

        for (CartItem item : cart.getItems()) {
            orderedItems.add(item.copy());
        }

        this.totalAmount = cart.calculateTotal();
        this.paymentMode = paymentMode;
        this.status = OrderStatus.PLACED;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getCustomerId() {
        return customer.getUserId();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void displayOrder() {
        System.out.println("\\n========== ORDER RECEIPT ==========");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Restaurant: " + restaurantName);
        for (CartItem item : orderedItems) {
            item.displayCartItem();
        }
        System.out.printf("Total: Rs. %.2f%n", totalAmount);
        System.out.println("Payment: " + paymentMode);
        System.out.println("Status: " + status);
        System.out.println("===================================");
    }
}
