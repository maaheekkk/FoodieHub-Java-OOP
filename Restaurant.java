import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Restaurant {
    private final int restaurantId;
    private final String restaurantName;
    private final ArrayList<FoodItem> menu;

    public Restaurant(int restaurantId, String restaurantName) {
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.menu = new ArrayList<>();
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public List<FoodItem> getMenu() {
        return Collections.unmodifiableList(menu);
    }

    public FoodItem findFoodItem(int itemId) {
        for (FoodItem item : menu) {
            if (item.getItemId() == itemId) {
                return item;
            }
        }
        return null;
    }

    public boolean addFoodItem(FoodItem item) {
        if (findFoodItem(item.getItemId()) != null) {
            return false;
        }
        menu.add(item);
        return true;
    }

    public boolean removeFoodItem(int itemId) {
        return menu.removeIf(item -> item.getItemId() == itemId);
    }

    public void displayMenu() {
        System.out.println("\\n--- " + restaurantName + " MENU ---");
        if (menu.isEmpty()) {
            System.out.println("No food items available.");
            return;
        }
        System.out.printf("%-5s %-22s %s%n", "ID", "FOOD ITEM", "PRICE");
        for (FoodItem item : menu) {
            item.displayFoodItem();
        }
    }
}
