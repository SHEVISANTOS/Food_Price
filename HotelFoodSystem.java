import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

class FoodItem {
    private String name;
    private double price;
    private int quantity;

    public FoodItem(String name, double price) {
        this.name = name;
        this.price = price;
        this.quantity = 0;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getTotalPrice() { return price * quantity; }
}

public class HotelFoodSystem {
    private static Map<String, Double> menu = new LinkedHashMap<>();
    private static List<FoodItem> order = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    static {
        menu.put("Butter Chicken", 320.0);
        menu.put("Paneer Tikka", 280.0);
        menu.put("Chicken Biryani", 350.0);
        menu.put("Veg Biryani", 290.0);
        menu.put("Dal Makhani", 220.0);
        menu.put("Naan", 40.0);
        menu.put("Garlic Naan", 50.0);
        menu.put("Coca Cola", 60.0);
        menu.put("Mineral Water", 30.0);
        menu.put("Ice Cream", 120.0);
    }

    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("   🏨 WELCOME TO ROYAL HOTEL FOOD ORDERING SYSTEM");
        System.out.println("=".repeat(50));
        
        boolean running = true;
        while (running) {
            showMenu();
            System.out.println("\n" + "-".repeat(50));
            System.out.println("1. Add Item to Order");
            System.out.println("2. View Current Order");
            System.out.println("3. Generate Final Bill");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1 -> addItem();
                case 2 -> viewOrder();
                case 3 -> {
                    if (order.isEmpty()) {
                        System.out.println("\n❌ No items in order!");
                    } else {
                        generateBill();
                        running = false;
                    }
                }
                case 4 -> {
                    System.out.println("\nThank you for visiting Royal Hotel! 👋");
                    running = false;
                }
                default -> System.out.println("\n❌ Invalid option! Please try again.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n🍽️  OUR MENU:");
        System.out.println("-".repeat(50));
        int index = 1;
        for (Map.Entry<String, Double> entry : menu.entrySet()) {
            System.out.printf("%d. %-20s ₹%.2f\n", 
                index++, entry.getKey(), entry.getValue());
        }
    }

    private static void addItem() {
        System.out.print("\nEnter item number (1-" + menu.size() + "): ");
        int itemNum = getIntInput();
        
        if (itemNum < 1 || itemNum > menu.size()) {
            System.out.println("\n❌ Invalid item number!");
            return;
        }
        
        String itemName = (String) menu.keySet().toArray()[itemNum - 1];
        double itemPrice = menu.get(itemName);
        
        System.out.print("Enter quantity: ");
        int qty = getIntInput();
        
        if (qty <= 0) {
            System.out.println("\n❌ Quantity must be positive!");
            return;
        }
        
        boolean found = false;
        for (FoodItem item : order) {
            if (item.getName().equals(itemName)) {
                item.setQuantity(item.getQuantity() + qty);
                found = true;
                break;
            }
        }
        
        if (!found) {
            FoodItem newItem = new FoodItem(itemName, itemPrice);
            newItem.setQuantity(qty);
            order.add(newItem);
        }
        
        System.out.printf("\n✅ Added %d x %s to your order!\n", qty, itemName);
    }

    private static void viewOrder() {
        if (order.isEmpty()) {
            System.out.println("\n🛒 Your order is empty!");
            return;
        }
        
        System.out.println("\n📋 CURRENT ORDER:");
        System.out.println("-".repeat(50));
        double total = 0.0;
        int index = 1;
        
        for (FoodItem item : order) {
            double itemTotal = item.getTotalPrice();
            total += itemTotal;
            System.out.printf("%d. %-20s %3d x ₹%.2f = ₹%.2f\n", 
                index++, item.getName(), item.getQuantity(), 
                item.getPrice(), itemTotal);
        }
        
        System.out.println("-".repeat(50));
        System.out.printf("TOTAL AMOUNT: ₹%.2f\n", total);
    }

    private static void generateBill() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           🧾 FINAL BILL");
        System.out.println("=".repeat(50));
        System.out.println("Royal Hotel, Mumbai");
        System.out.println("GSTIN: 27ABCDE1234F1Z5");
        System.out.println("Date: " + LocalDateTime.now().format(formatter));
        System.out.println("-".repeat(50));
        
        double subtotal = 0.0;
        for (FoodItem item : order) {
            double itemTotal = item.getTotalPrice();
            subtotal += itemTotal;
            System.out.printf("%-25s %2d x ₹%.2f = ₹%.2f\n", 
                item.getName(), item.getQuantity(), 
                item.getPrice(), itemTotal);
        }
        
        double tax = subtotal * 0.18;
        double total = subtotal + tax;
        
        System.out.println("-".repeat(50));
        System.out.printf("%-30s ₹%.2f\n", "Subtotal:", subtotal);
        System.out.printf("%-30s ₹%.2f (18%% GST)\n", "Tax:", tax);
        System.out.println("=".repeat(50));
        System.out.printf("%-30s ₹%.2f\n", "TOTAL PAYABLE:", total);
        System.out.println("=".repeat(50));
        System.out.println("Thank you for dining with us!");
        System.out.println("Scan QR code for digital receipt");
        System.out.println("=".repeat(50));
    }

    // ✅ THIS WAS MISSING - NOW ADDED
    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}