import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Restaurant> restaurants = new ArrayList<>();
    private static final OrderService orderService = new OrderService();
    private static int nextFoodId = 7;

    public static void main(String[] args) {
        initializeRestaurants();

        System.out.println("======================================");
        System.out.println("          WELCOME TO FOODIEHUB");
        System.out.println("======================================");

        boolean running = true;
        while (running) {
            System.out.println("\\n1. Customer");
            System.out.println("2. Admin");
            System.out.println("0. Exit");

            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    customerLogin();
                    break;
                case 2:
                    adminLogin();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using FoodieHub!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    private static void initializeRestaurants() {
        Restaurant first = new Restaurant(1, "Food Palace");
        first.addFoodItem(new FoodItem(1, "Pizza", 250));
        first.addFoodItem(new FoodItem(2, "Burger", 120));
        first.addFoodItem(new FoodItem(3, "Pasta", 180));

        Restaurant second = new Restaurant(2, "Spice Garden");
        second.addFoodItem(new FoodItem(4, "Paneer Tikka", 220));
        second.addFoodItem(new FoodItem(5, "Biryani", 200));
        second.addFoodItem(new FoodItem(6, "Noodles", 150));

        restaurants.add(first);
        restaurants.add(second);
    }

    private static void customerLogin() {
        System.out.println("\\n--- CUSTOMER DETAILS ---");
        int id = readInt("Enter customer ID: ");
        String name = readLine("Enter name: ");
        String email = readLine("Enter email: ");

        Customer customer = new Customer(id, name, email);
        customer.displayDetails();
        customerMenu(customer, new Cart());
    }

    private static void customerMenu(Customer customer, Cart cart) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\\n========== CUSTOMER MENU ==========");
            System.out.println("1. View restaurants");
            System.out.println("2. Browse a restaurant menu");
            System.out.println("3. Add food to cart");
            System.out.println("4. Remove food from cart");
            System.out.println("5. Update item quantity");
            System.out.println("6. View cart");
            System.out.println("7. Place order");
            System.out.println("8. Cancel an order");
            System.out.println("9. View my order history");
            System.out.println("0. Logout");

            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    displayRestaurants();
                    break;
                case 2: {
                    Restaurant restaurant = selectRestaurant();
                    if (restaurant != null) restaurant.displayMenu();
                    break;
                }
                case 3:
                    addFoodToCart(cart);
                    break;
                case 4: {
                    int id = readInt("Enter food item ID to remove: ");
                    if (cart.removeItem(id)) System.out.println("Item removed.");
                    else System.out.println("Item not found in cart.");
                    break;
                }
                case 5: {
                    int id = readInt("Enter food item ID: ");
                    int quantity = readInt("Enter new quantity (0 removes item): ");
                    if (cart.updateQuantity(id, quantity))
                        System.out.println("Cart updated.");
                    else
                        System.out.println("Item not found in cart.");
                    break;
                }
                case 6:
                    cart.displayCart();
                    break;
                case 7:
                    placeOrder(customer, cart);
                    break;
                case 8: {
                    int orderId = readInt("Enter order ID to cancel: ");
                    orderService.cancelOrder(orderId, customer.getUserId());
                    break;
                }
                case 9:
                    orderService.displayOrderHistory(customer.getUserId());
                    break;
                case 0:
                    loggedIn = false;
                    System.out.println("Logged out.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void displayRestaurants() {
        System.out.println("\\n------ AVAILABLE RESTAURANTS ------");
        for (Restaurant restaurant : restaurants) {
            System.out.println(restaurant.getRestaurantId() + ". "
                    + restaurant.getRestaurantName());
        }
    }

    private static Restaurant selectRestaurant() {
        displayRestaurants();
        int id = readInt("Enter restaurant ID: ");
        for (Restaurant restaurant : restaurants) {
            if (restaurant.getRestaurantId() == id) return restaurant;
        }
        System.out.println("Restaurant not found.");
        return null;
    }

    private static void addFoodToCart(Cart cart) {
        Restaurant restaurant = selectRestaurant();
        if (restaurant == null) return;

        restaurant.displayMenu();
        int itemId = readInt("Enter food item ID to add: ");
        FoodItem item = restaurant.findFoodItem(itemId);

        if (item == null) {
            System.out.println("Food item not found in this restaurant.");
            return;
        }
        cart.addItem(item, restaurant.getRestaurantId());
    }

    private static void placeOrder(Customer customer, Cart cart) {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        cart.displayCart();
        System.out.println("\\nPayment methods:");
        System.out.println("1. UPI");
        System.out.println("2. Cash on delivery");
        int choice = readInt("Choose payment method: ");

        Payment payment;
        PaymentMode mode;

        if (choice == 1) {
            String upiId = readLine("Enter UPI ID: ");
            if (upiId.trim().isEmpty()) {
                System.out.println("UPI ID cannot be empty.");
                return;
            }
            payment = new UpiPayment(upiId);
            mode = PaymentMode.UPI;
        } else if (choice == 2) {
            payment = new CashPayment();
            mode = PaymentMode.CASH;
        } else {
            System.out.println("Invalid payment option. Order not placed.");
            return;
        }

        // Payment is simulated for this academic project.
        double amount = cart.calculateTotal();
        if (!payment.pay(amount)) {
            System.out.println("Payment failed. Order not placed.");
            return;
        }

        String restaurantName = getRestaurantName(cart.getRestaurantId());
        OrderOperations operations = orderService;
        Order order = operations.placeOrder(customer, cart, restaurantName, mode);

        if (order != null) {
            order.displayOrder();
            cart.clearCart();
        }
    }

    private static String getRestaurantName(Integer restaurantId) {
        if (restaurantId == null) return "Unknown";
        for (Restaurant restaurant : restaurants) {
            if (restaurant.getRestaurantId() == restaurantId) {
                return restaurant.getRestaurantName();
            }
        }
        return "Unknown";
    }

    private static void adminLogin() {
        System.out.println("\\n--- ADMIN ACCESS (DEMO) ---");
        String password = readLine("Enter demo password (admin123): ");
        if (!password.equals("admin123")) {
            System.out.println("Incorrect password.");
            return;
        }

        Admin admin = new Admin(900, "FoodieHub Admin", "admin@foodiehub.com");
        admin.displayDetails();

        boolean active = true;
        while (active) {
            System.out.println("\\n========== ADMIN MENU ==========");
            System.out.println("1. View restaurants and menus");
            System.out.println("2. Add food item");
            System.out.println("3. Remove food item");
            System.out.println("4. View all orders");
            System.out.println("0. Logout");

            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    for (Restaurant restaurant : restaurants) {
                        restaurant.displayMenu();
                    }
                    break;
                case 2:
                    addFoodAsAdmin();
                    break;
                case 3:
                    removeFoodAsAdmin();
                    break;
                case 4:
                    orderService.displayAllOrders();
                    break;
                case 0:
                    active = false;
                    System.out.println("Admin logged out.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addFoodAsAdmin() {
        Restaurant restaurant = selectRestaurant();
        if (restaurant == null) return;

        String name = readLine("Enter food name: ");
        double price = readDouble("Enter price: ");
        if (price <= 0) {
            System.out.println("Price must be greater than zero.");
            return;
        }

        FoodItem item = new FoodItem(nextFoodId++, name, price);
        if (restaurant.addFoodItem(item)) {
            System.out.println("Food item added successfully. New ID: "
                    + item.getItemId());
        } else {
            System.out.println("Could not add food item.");
        }
    }

    private static void removeFoodAsAdmin() {
        Restaurant restaurant = selectRestaurant();
        if (restaurant == null) return;

        restaurant.displayMenu();
        int itemId = readInt("Enter food item ID to remove: ");
        if (restaurant.removeFoodItem(itemId)) {
            System.out.println("Food item removed successfully.");
        } else {
            System.out.println("Food item not found.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}
