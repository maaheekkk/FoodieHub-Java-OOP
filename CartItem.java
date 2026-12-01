public class CartItem {
    private final FoodItem foodItem;
    private int quantity;

    public CartItem(FoodItem foodItem, int quantity) {
        if (foodItem == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid cart item.");
        }
        this.foodItem = foodItem;
        this.quantity = quantity;
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return foodItem.getPrice() * quantity;
    }

    public CartItem copy() {
        return new CartItem(foodItem, quantity);
    }

    public void displayCartItem() {
        System.out.printf("%-20s x %-3d Rs. %.2f%n",
                foodItem.getName(), quantity, getSubtotal());
    }
}
