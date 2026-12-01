import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cart {
    private final ArrayList<CartItem> items;
    private Integer restaurantId;

    public Cart() {
        items = new ArrayList<>();
        restaurantId = null;
    }

    public boolean addItem(FoodItem foodItem, int selectedRestaurantId) {
        if (foodItem == null) {
            return false;
        }

        // One cart can contain items from only one restaurant.
        if (restaurantId != null && restaurantId != selectedRestaurantId) {
            System.out.println("Your cart contains items from another restaurant.");
            System.out.println("Place the current order or clear the cart first.");
            return false;
        }

        restaurantId = selectedRestaurantId;

        for (CartItem item : items) {
            if (item.getFoodItem().getItemId() == foodItem.getItemId()) {
                item.setQuantity(item.getQuantity() + 1);
                System.out.println("Quantity increased for " + foodItem.getName() + ".");
                return true;
            }
        }

        items.add(new CartItem(foodItem, 1));
        System.out.println(foodItem.getName() + " added to cart.");
        return true;
    }

    public boolean removeItem(int itemId) {
        boolean removed = items.removeIf(
                item -> item.getFoodItem().getItemId() == itemId);
        if (items.isEmpty()) {
            restaurantId = null;
        }
        return removed;
    }

    public boolean updateQuantity(int itemId, int quantity) {
        for (CartItem item : items) {
            if (item.getFoodItem().getItemId() == itemId) {
                if (quantity <= 0) {
                    return removeItem(itemId);
                }
                item.setQuantity(quantity);
                return true;
            }
        }
        return false;
    }

    public double calculateTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public Integer getRestaurantId() {
        return restaurantId;
    }

    public void clearCart() {
        items.clear();
        restaurantId = null;
    }

    public void displayCart() {
        if (isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\\n----------- YOUR CART -----------");
        for (CartItem item : items) {
            item.displayCartItem();
        }
        System.out.printf("Total: Rs. %.2f%n", calculateTotal());
    }
}
