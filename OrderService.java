import java.util.ArrayList;

public class OrderService implements OrderOperations {
    private final ArrayList<Order> orders;
    private int nextOrderId;

    public OrderService() {
        orders = new ArrayList<>();
        nextOrderId = 1001;
    }

    @Override
    public Order placeOrder(Customer customer, Cart cart,
                            String restaurantName, PaymentMode paymentMode) {
        if (cart == null || cart.isEmpty()) {
            System.out.println("Cart is empty. Cannot place an order.");
            return null;
        }

        Order order = new Order(nextOrderId++, customer, cart,
                restaurantName, paymentMode);
        orders.add(order);
        return order;
    }

    @Override
    public boolean cancelOrder(int orderId, int customerId) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId
                    && order.getCustomerId() == customerId) {
                if (order.getStatus() != OrderStatus.PLACED) {
                    System.out.println("Only placed orders can be cancelled.");
                    return false;
                }
                order.setStatus(OrderStatus.CANCELLED);
                System.out.println("Order " + orderId + " cancelled.");
                return true;
            }
        }
        System.out.println("Order not found for this customer.");
        return false;
    }

    @Override
    public void displayOrderHistory(int customerId) {
        boolean found = false;
        for (Order order : orders) {
            if (order.getCustomerId() == customerId) {
                order.displayOrder();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No orders found.");
        }
    }

    public void displayAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders have been placed.");
            return;
        }
        for (Order order : orders) {
            order.displayOrder();
        }
    }
}
