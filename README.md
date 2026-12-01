
#FOODIEHUB - JAVA OOP FOOD ORDERING PLATFORM
===========================================

PROJECT TYPE
Console-based Java application. No external libraries or database required.

REQUIREMENTS
- JDK 8 or newer
- All .java files in the same folder

HOW TO RUN

1. Open a terminal in this folder.
2. Compile all Java files:

   javac *.java

3. Run the application:

   java Main

ADMIN DEMO PASSWORD
admin123

FEATURES
- Customer details and customer menu
- Browse restaurants and food menus
- Add food to cart
- Increase quantity when the same item is added again
- Remove items and update quantities
- Calculate cart total
- Place orders and generate order IDs
- Simulated UPI and cash-on-delivery payment
- Cancel placed orders
- View customer order history
- Admin can add/remove menu items and view all orders
- One cart is restricted to one restaurant at a time

OOP CONCEPTS
1. Abstraction: abstract User class and Payment/OrderOperations interfaces.
2. Interfaces: Payment and OrderOperations.
3. Collections: ArrayList is used for restaurants, menu items, cart items and orders.
4. Enums: OrderStatus and PaymentMode.
5. Polymorphism: Payment references can refer to UpiPayment or CashPayment;
   User references can refer to Customer or Admin.
6. Encapsulation: fields are private and accessed through methods.

IMPORTANT LIMITATIONS
- This is an academic console demonstration.
- Payments are simulated; no real payment is processed.
- Data is stored in memory and resets when the program exits.
- Login is a simple demonstration, not production authentication.
- No real delivery tracking or online restaurant service is connected.

SUGGESTED DEMO
1. Start the program and select Customer.
2. Enter customer ID 101, name Aarav and an email.
3. Browse restaurants and select Food Palace.
4. Add Pizza (ID 1), Burger (ID 2), then Pizza again.
5. View cart: expected total is Rs. 620.
6. Place the order and select UPI or cash.
7. View order history.
8. Cancel the order using its displayed order ID.
9. Log out, select Admin and enter admin123.
10. Demonstrate adding/removing a menu item and viewing all orders.
