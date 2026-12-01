public class FoodItem {
    private final int itemId;
    private final String name;
    private final double price;

    public FoodItem(int itemId, String name, double price) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Food name cannot be empty.");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero.");
        }
        this.itemId = itemId;
        this.name = name.trim();
        this.price = price;
    }

    public int getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void displayFoodItem() {
        System.out.printf("%-5d %-22s Rs. %.2f%n", itemId, name, price);
    }
}
