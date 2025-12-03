import java.util.*;
import java.io.Console;
import java.text.DecimalFormat;

public class CuyaRetailStoreManagementV3 {

    //============================
    // ANSI Color Codes
    //============================
    public static final String ANSI_RESET = "\u001b[0m";
    public static final String ANSI_YELLOW = "\u001b[33m";
    public static final String ANSI_GREEN = "\u001b[32m";
    public static final String ANSI_RED = "\u001b[31m";
    public static final String ANSI_BLUE = "\u001b[34m";
    public static final String ANSI_CYAN = "\u001b[36m";
    public static final String ANSI_PURPLE = "\u001b[35m";
    public static final String ANSI_WHITE = "\u001b[37m";
    public static final String ANSI_BOLD = "\u001b[1m";

    //============================
    // Data Structures
    //============================
    
    // Product Class
    static class Product {
        int id;
        String name;
        double price;
        int qty;

        Product(int id, String name, double price, int qty) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.qty = qty;
        }

        public String toString() {
            return String.format("%-10d %-25s %-10s %-10d", 
                id, name, "PHP " + formatter.format(price), qty);
        }
    }
    
    // User Class for Login/Employee Management
    static class User {
        String username;
        String password;
        String role; // "Admin" or "Employee"

        User(String username, String password, String role) {
            this.username = username;
            this.password = password;
            this.role = role;
        }
    }

    // Customer Class for Loyalty Points
    static class Customer {
        int id;
        String name;
        String phone;
        int loyaltyPoints;

        Customer(int id, String name, String phone, int loyaltyPoints) {
            this.id = id;
            this.name = name;
            this.phone = phone;
            this.loyaltyPoints = loyaltyPoints;
        }

        public String toString() {
            return String.format("%-10d %-25s %-15s %-10d", 
                id, name, phone, loyaltyPoints);
        }
    }

    // Supplier Class
    static class Supplier {
        int id;
        String name;
        String contactPerson;
        String phone;

        Supplier(int id, String name, String contactPerson, String phone) {
            this.id = id;
            this.name = name;
            this.contactPerson = contactPerson;
            this.phone = phone;
        }
    }


    static ArrayList<Product> inventory = new ArrayList<>();
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Supplier> suppliers = new ArrayList<>();
    
    static int nextProductId = 101;
    static int nextCustomerId = 1;
    static int nextSupplierId = 501;
    
    static User loggedInUser = null;
    static double totalSales = 0.0;
    static Scanner input = new Scanner(System.in);
    static DecimalFormat formatter = new DecimalFormat("#,##0.00");

    //============================
    // INITIALIZATION & PRELOAD
    //============================
    static void initializeData() {
        // Preloaded Users
        users.add(new User("admin", "admin123", "Admin"));
        users.add(new User("employee1", "pass123", "Employee"));
        
        // Preloaded Products
        inventory.add(new Product(nextProductId++, "T-Shirt - Small", 500.00, 50));
        inventory.add(new Product(nextProductId++, "Jeans - 32x32", 1200.00, 30));
        inventory.add(new Product(nextProductId++, "Sneakers - US 9", 2500.00, 20));
        inventory.add(new Product(nextProductId++, "Laptop Bag", 850.50, 45));
        
        // Preloaded Customers
        customers.add(new Customer(nextCustomerId++, "Romm James Cuya", "09760791479", 150));
        customers.add(new Customer(nextCustomerId++, "Lebromm James Harden", "09662983903", 500));
        
        // Preloaded Suppliers
        suppliers.add(new Supplier(nextSupplierId++, "Alpha Garments Co.", "Mr. A", "02-8123456"));
        suppliers.add(new Supplier(nextSupplierId++, "Best Footwear Inc.", "Ms. B", "02-8765432"));
    }

    //============================
    // SCREEN CLEAR & UI UTILS
    //============================

    static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.println("Could not clear screen.");
        }
    }

    static void pause() {
        System.out.println("\n" + ANSI_YELLOW + "Press Enter to continue..." + ANSI_RESET);
        input.nextLine(); 

        // if (input.hasNextLine()) {
        //     input.nextLine();
        // } else {
        //     // Handle case where input buffer might already be clear
        // }
    }

    static void loadingBar(int n) {
        System.out.print(ANSI_GREEN + ANSI_BOLD + "Processing: [");
        for(int i = 0; i < n; i++) {
            System.out.print(" ");
        }
        System.out.print("]");
        System.out.print("\b".repeat(n+1)); // Move cursor back to the start of the spaces
        
        for(int i = 0; i < n; i++) {
            System.out.print("█");
            try { Thread.sleep(30); } catch(Exception e){}
        }
        System.out.println("]" + ANSI_RESET);
    }
    
    //============================
    // LOGIN SYSTEM
    //============================
    static boolean login() {
        clearScreen();
        printTitle("SYSTEM LOGIN");
        System.out.println(ANSI_BLUE + "=============================================================" + ANSI_RESET);
        
        System.out.print(ANSI_BOLD + ANSI_CYAN + "Enter Username: " + ANSI_RESET);
        String username = input.nextLine();
        
       
        String password;
        Console console = System.console();  // for secure and invisible password
        if (console != null) {
            password = new String(console.readPassword(ANSI_BOLD + ANSI_CYAN + "Enter Password: " + ANSI_RESET));
        } else {
            System.out.print(ANSI_BOLD + ANSI_CYAN + "Enter Password: " + ANSI_RESET);
            password = input.nextLine(); 
        }

        for (User u : users) {
            if (u.username.equals(username) && u.password.equals(password)) {
                loggedInUser = u;
                System.out.println(ANSI_GREEN + "\nLogin Successful! Welcome, " + u.username + "." + ANSI_RESET);
                System.out.print(ANSI_YELLOW + "Loading System " + ANSI_RESET);
                loadingBar(30);
                return true;
            }
        }

        System.out.println(ANSI_RED + "\nInvalid Credentials. Please try again." + ANSI_RESET);
        try { Thread.sleep(1500);} catch(Exception e){}
        return false;
    }


    //============================
    // UI FUNCTIONS
    //============================

    static void printTitle(String subTitle) {
        final String ANSI_RESET = "\u001B[0m";
        final String ANSI_BLUE = "\u001B[34m";
        final String ANSI_YELLOW = "\u001B[33m";
        final String ANSI_CYAN = "\u001B[36m";
        final String ANSI_BOLD = "\033[1m";

        String title = "ROMM'S RETAIL STORE MANAGEMENT";
        String version = "Version: 3.0";
        String author = "Author: Romm James";

        // Determine max visible length (ignore ANSI codes)
        int maxLength = Math.max(Math.max(title.length(), version.length()), Math.max(author.length(), subTitle.length()));
        int totalWidth = maxLength + 10; // extra padding

        // Function to remove ANSI codes for length calculation
        java.util.function.Function<String, String> stripAnsi = s -> s.replaceAll("\u001B\\[[;\\d]*m", "");

        // Center line function
        java.util.function.Function<String, String> centerLine = (line) -> {
            int visibleLength = stripAnsi.apply(line).length();
            int padding = totalWidth - visibleLength;
            int padStart = padding / 2;
            int padEnd = padding - padStart;
            return ANSI_BLUE + "#" + ANSI_RESET
                    + " ".repeat(Math.max(0, padStart))
                    + line
                    + " ".repeat(Math.max(0, padEnd))
                    + ANSI_BLUE + "#" + ANSI_RESET;
        };

        // Print banner
        System.out.println(ANSI_BLUE + "#".repeat(totalWidth + 2) + ANSI_RESET);
        System.out.println(ANSI_BLUE + "#" + ANSI_RESET + " ".repeat(totalWidth) + ANSI_BLUE + "#" + ANSI_RESET);
        System.out.println(centerLine.apply(ANSI_BOLD + ANSI_YELLOW + title + ANSI_RESET));
        System.out.println(centerLine.apply(ANSI_CYAN + version + ANSI_RESET));
        System.out.println(centerLine.apply(ANSI_CYAN + author + ANSI_RESET));
        System.out.println(centerLine.apply(ANSI_CYAN + subTitle + ANSI_RESET));
        System.out.println(ANSI_BLUE + "#" + ANSI_RESET + " ".repeat(totalWidth) + ANSI_BLUE + "#" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "#".repeat(totalWidth + 2) + ANSI_RESET);
    }



    static void printMenu() {
        System.out.println(ANSI_BLUE + "=============================================================" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "│" + ANSI_RESET + "                         " + ANSI_BOLD + ANSI_GREEN + "MAIN MENU" + ANSI_RESET + "                          " + ANSI_BLUE + "│" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "│ ---------------------------------------------------------- │" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "│" + ANSI_RESET + " 1. Inventory Manager  (Product Stock)                      " + ANSI_BLUE + "│" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "│" + ANSI_RESET + " 2. Billing / Checkout (Sales Process)                      " + ANSI_BLUE + "│" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "│" + ANSI_RESET + " 3. Sales Report       (Revenue Summary)                    " + ANSI_BLUE + "│" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "│" + ANSI_RESET + " 4. Customer Manager   (Loyalty Points)                     " + ANSI_BLUE + "│" + ANSI_RESET);
        
        if (loggedInUser != null && loggedInUser.role.equals("Admin")) {
            System.out.println(ANSI_BLUE + "│ ---------------------------------------------------------- │" + ANSI_RESET);
            System.out.println(ANSI_BLUE + "│" + ANSI_RESET + " 5. User Manager       (Add/Edit Employees)                 " + ANSI_BLUE + "│" + ANSI_RESET);
            System.out.println(ANSI_BLUE + "│" + ANSI_RESET + " 6. Supplier Manager   (Vendor List)                        " + ANSI_BLUE + "│" + ANSI_RESET);
            System.out.println(ANSI_BLUE + "│" + ANSI_RESET + " 7. Exit System                                             " + ANSI_BLUE + "│" + ANSI_RESET);
        } else {
            System.out.println(ANSI_BLUE + "│" + ANSI_RESET + " 5. Exit System                                           " + ANSI_BLUE + "│" + ANSI_RESET);
        }

        System.out.println(ANSI_BLUE + "=============================================================" + ANSI_RESET);
        System.out.print(ANSI_BOLD + ANSI_YELLOW + "Logged in as " + loggedInUser.role + " (" + loggedInUser.username + "). Please select an option: " + ANSI_RESET);
    }

    //============================
    // INVENTORY MANAGER
    //============================

    static void inventoryMenu() {
        int choice;

        do {
            clearScreen();
            System.out.println(ANSI_BOLD + ANSI_PURPLE + "================ INVENTORY MANAGER ================" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "1. Add Product" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "2. View Products" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "3. Search Product" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "4. Update Product" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "5. Delete Product" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "6. Back" + ANSI_RESET);
            System.out.print(ANSI_YELLOW + "Select: " + ANSI_RESET);
            
            try {
                choice = input.nextInt();
            } catch (InputMismatchException e) {
                choice = -1;
            }
            input.nextLine(); // Consume newline

            clearScreen();

            switch(choice) {
                case 1 -> addProduct();
                case 2 -> viewProducts();
                case 3 -> searchProduct();
                case 4 -> updateProduct();
                case 5 -> deleteProduct();
                case 6 -> {
                    System.out.println(ANSI_CYAN + "Returning to main menu..." + ANSI_RESET);
                    try { Thread.sleep(500);} catch(Exception e){}
                }
                default -> System.out.println(ANSI_RED + "Invalid choice!" + ANSI_RESET);
            }

            if (choice != 6) {
                pause();
            }

        } while (choice != 6);
    }


    static void addProduct() {
        System.out.println(ANSI_BOLD + ANSI_GREEN + "ADD NEW PRODUCT" + ANSI_RESET);
        System.out.println("-------------------------");
        
        int id = nextProductId++;
        System.out.println("Generated Product ID: " + ANSI_BOLD + id + ANSI_RESET);
        
        System.out.print("Enter Product Name: ");
        String name = input.nextLine();
        
        double price = -1.0;
        int qty = -1;

        while (price <= 0) {
            System.out.print("Enter Price (PHP): ");
            try {
                price = input.nextDouble();
                if (price <= 0) System.out.println(ANSI_RED + "Price must be positive." + ANSI_RESET);
            } catch (InputMismatchException e) {
                System.out.println(ANSI_RED + "Invalid price format." + ANSI_RESET);
                input.nextLine(); // clear invalid input
            }
        }

        while (qty < 0) {
            System.out.print("Enter Quantity: ");
            try {
                qty = input.nextInt();
                if (qty < 0) System.out.println(ANSI_RED + "Quantity cannot be negative." + ANSI_RESET);
            } catch (InputMismatchException e) {
                System.out.println(ANSI_RED + "Invalid quantity format." + ANSI_RESET);
                input.nextLine(); // clear invalid input
            }
        }
        input.nextLine(); // Consume newline

        inventory.add(new Product(id, name, price, qty));
        System.out.println(ANSI_GREEN + "\nProduct " + name + " added successfully with ID " + id + "!" + ANSI_RESET);
    }

    static void viewProducts() {
        System.out.println(ANSI_BOLD + ANSI_CYAN + "INVENTORY LIST" + ANSI_RESET);
        System.out.printf(ANSI_BOLD + ANSI_WHITE + "%-10s %-25s %-10s %-10s\n" + ANSI_RESET, "ID", "NAME", "PRICE (PHP)", "QTY");
        System.out.println(ANSI_CYAN + "--------------------------------------------------------" + ANSI_RESET);
        if (inventory.isEmpty()) {
            System.out.println(ANSI_RED + "Inventory is empty." + ANSI_RESET);
            return;
        }
        for (Product p : inventory) {
            System.out.println(p);
        }
    }

    static Product findProduct(int id) {
        for (Product p : inventory) {
            if (p.id == id) return p;
        }
        return null;
    }

    static void searchProduct() {
        System.out.print("Enter Product ID: ");
        int id;
        try {
            id = input.nextInt();
        } catch (InputMismatchException e) {
            System.out.println(ANSI_RED + "Invalid ID format." + ANSI_RESET);
            input.nextLine();
            return;
        }
        input.nextLine(); 
        
        Product p = findProduct(id);
        if (p == null) {
            System.out.println(ANSI_RED + "Product Not Found." + ANSI_RESET);
        } else {
            System.out.println(ANSI_GREEN + "FOUND: " + ANSI_RESET + p.name + " | Price: " + ANSI_BOLD + "PHP " + formatter.format(p.price) + ANSI_RESET + " | Qty: " + ANSI_BOLD + p.qty + ANSI_RESET);
        }
    }

    static void updateProduct() {
        System.out.print("Enter Product ID to Update: ");
        int id;
        try {
            id = input.nextInt();
        } catch (InputMismatchException e) {
            System.out.println(ANSI_RED + "Invalid ID format." + ANSI_RESET);
            input.nextLine();
            return;
        }
        input.nextLine(); // Consume newline
        
        Product p = findProduct(id);

        if (p == null) {
            System.out.println(ANSI_RED + "Product Not Found." + ANSI_RESET);
            return;
        }
        
        System.out.println(ANSI_YELLOW + "Current Product: " + p.name + " (Price: PHP" + formatter.format(p.price) + ", Qty: " + p.qty + ")" + ANSI_RESET);
        System.out.println("Leave blank for Name, or enter negative number for Price/Quantity, to skip update.");

        System.out.print("New Name (Current: " + p.name + "): ");
        String name = input.nextLine();
        if (!name.trim().isEmpty()) {
            p.name = name;
        }

        System.out.print("New Price (Current: PHP " + formatter.format(p.price) + "): ");
        try {
            double price = input.nextDouble();
            if (price >= 0) {
                p.price = price;
            } else {
                System.out.println(ANSI_CYAN + "Price update skipped." + ANSI_RESET);
            }
        } catch (InputMismatchException e) {
            System.out.println(ANSI_CYAN + "Price update skipped (Invalid input)." + ANSI_RESET);
            input.nextLine(); // clear invalid input
        }

        System.out.print("New Quantity (Current: " + p.qty + "): ");
        try {
            int qty = input.nextInt();
            if (qty >= 0) {
                p.qty = qty;
            } else {
                System.out.println(ANSI_CYAN + "Quantity update skipped." + ANSI_RESET);
            }
        } catch (InputMismatchException e) {
            System.out.println(ANSI_CYAN + "Quantity update skipped (Invalid input)." + ANSI_RESET);
        }
        input.nextLine(); // Consume newline

        System.out.println(ANSI_GREEN + "\nProduct " + id + " Updated Successfully!" + ANSI_RESET);
    }

    static void deleteProduct() {
        System.out.print("Enter Product ID to Delete: ");
        int id;
        try {
            id = input.nextInt();
        } catch (InputMismatchException e) {
            System.out.println(ANSI_RED + "Invalid ID format." + ANSI_RESET);
            input.nextLine();
            return;
        }
        input.nextLine();

        Product p = findProduct(id);

        if (p == null) {
            System.out.println(ANSI_RED + "Product Not Found." + ANSI_RESET);
            return;
        }

        inventory.remove(p);
        System.out.println(ANSI_GREEN + "Product " + p.name + " Deleted Successfully!" + ANSI_RESET);
    }

    //============================
    // BILLING SYSTEM / ORDER PROCESS
    //============================
    static void billingSystem() {
        clearScreen();
        printTitle("BILLING / CHECKOUT");
        
        HashMap<Product, Integer> cart = new HashMap<>();
        double billTotal = 0;
        
        Customer currentCustomer = null;
        int loyaltyPointsUsed = 0;

        // --- Customer Lookup ---
        System.out.print(ANSI_CYAN + "Enter Customer Phone (or 0 for non-member): " + ANSI_RESET);
        String phone = input.nextLine();
        
        if (!phone.equals("0")) {
            for (Customer c : customers) {
                if (c.phone.equals(phone)) {
                    currentCustomer = c;
                    System.out.println(ANSI_GREEN + "Member Found: " + c.name + ". Points: " + c.loyaltyPoints + ANSI_RESET);
                    break;
                }
            }
            if (currentCustomer == null) {
                System.out.println(ANSI_RED + "Customer not found." + ANSI_RESET);
            }
        }

        // --- Adding Items to Cart ---
        System.out.println("\n--- Add Items --- (Enter '0' for Product ID to finish)");
        while (true) {
            System.out.print("Enter Product ID: ");
            int id;
            try {
                id = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println(ANSI_RED + "Invalid ID format. Try again." + ANSI_RESET);
                input.nextLine();
                continue;
            }
            input.nextLine(); // Consume newline
            
            if (id == 0) break;

            Product p = findProduct(id);
            if (p == null) {
                System.out.println(ANSI_RED + "Product not found." + ANSI_RESET);
                continue;
            }

            System.out.print("Quantity: ");
            int qty;
            try {
                qty = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println(ANSI_RED + "Invalid quantity format. Try again." + ANSI_RESET);
                input.nextLine();
                continue;
            }
            input.nextLine(); // Consume newline

            if (qty > p.qty) {
                System.out.println(ANSI_RED + "Not enough stock! Max available: " + p.qty + ANSI_RESET);
                continue;
            }
            
            // Add to cart (Product copy to prevent direct inventory manipulation before final checkout)
            Product cartProduct = findProduct(id);
            cart.put(cartProduct, cart.getOrDefault(cartProduct, 0) + qty);
            
            double cost = qty * p.price;
            billTotal += cost;

            System.out.println(ANSI_GREEN + "Added: " + p.name + " (" + qty + ") for " + "PHP " + formatter.format(cost) + ANSI_RESET);
            System.out.println(ANSI_YELLOW + "Current Total: " + "PHP" + formatter.format(billTotal) + ANSI_RESET);
        }
        
        if (billTotal == 0) {
            System.out.println(ANSI_RED + "\nNo items in the cart. Cancelling transaction." + ANSI_RESET);
            pause();
            return;
        }
        
        // --- Loyalty Points Redemption ---
        if (currentCustomer != null && currentCustomer.loyaltyPoints > 0) {
            System.out.println("\n" + ANSI_PURPLE + "--- Loyalty Points ---" + ANSI_RESET);
            System.out.println("You have " + currentCustomer.loyaltyPoints + " points. (100 points = PHP 10 discount)");
            System.out.print("Enter points to use (Max: " + currentCustomer.loyaltyPoints + ", 0 to skip): ");
            try {
                loyaltyPointsUsed = input.nextInt();
            } catch (InputMismatchException e) {
                loyaltyPointsUsed = 0;
            }
            input.nextLine();

            if (loyaltyPointsUsed > currentCustomer.loyaltyPoints) {
                loyaltyPointsUsed = currentCustomer.loyaltyPoints;
                System.out.println(ANSI_YELLOW + "Used maximum available points: " + loyaltyPointsUsed + ANSI_RESET);
            }
            
            double discount = (double)loyaltyPointsUsed / 100 * 10;
            billTotal -= discount;
            billTotal = Math.max(0, billTotal); // Ensure total is not negative
            System.out.println(ANSI_GREEN + "Discount Applied: PHP " + formatter.format(discount) + ANSI_RESET);
            System.out.println(ANSI_BOLD + ANSI_WHITE + "New Total: PHP " + formatter.format(billTotal) + ANSI_RESET);
        }

        // --- Payment Method ---
        System.out.println("\n" + ANSI_CYAN + "--- Payment Method ---" + ANSI_RESET);
        System.out.println("1. Cash");
        System.out.println("2. Digital Payment (GCash/Bank)");
        System.out.print("Select Payment Type: ");
        int paymentChoice;
        try {
            paymentChoice = input.nextInt();
        } catch (InputMismatchException e) {
            paymentChoice = 0;
        }
        input.nextLine();

        String paymentDetails = "";
        if (paymentChoice == 2) {
            System.out.print("Enter Payment Details (e.g., GCash Ref #, Bank Acc #): ");
            paymentDetails = input.nextLine();
            System.out.println(ANSI_YELLOW + "Details Recorded: " + paymentDetails + ANSI_RESET);
        }
        
        // --- Final Checkout ---
        System.out.println("\n" + ANSI_BOLD + "FINAL TOTAL BILL: PHP " + formatter.format(billTotal) + ANSI_RESET);
        
        System.out.print("Confirm Sale? (y/n): ");
        String confirm = input.nextLine();

        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println(ANSI_RED + "Sale Cancelled. Inventory not updated." + ANSI_RESET);
            pause();
            return;
        }

        System.out.println("\n" + ANSI_YELLOW + "Generating Bill and Updating Inventory..." + ANSI_RESET);
        loadingBar(30);

        // Update Inventory & Sales Record
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            Product p = entry.getKey();
            int qtySold = entry.getValue();
            p.qty -= qtySold; // Update stock
        }
        
        totalSales += billTotal;
        
        // Update Customer Loyalty Points
        if (currentCustomer != null) {
            currentCustomer.loyaltyPoints -= loyaltyPointsUsed; // Deduct used points
            int earnedPoints = (int)(billTotal / 10.0); // Earn 1 point for every PHP 10 spent
            currentCustomer.loyaltyPoints += earnedPoints;
            System.out.println(ANSI_GREEN + "\nCustomer " + currentCustomer.name + " earned " + earnedPoints + " loyalty points." + ANSI_RESET);
            System.out.println(ANSI_GREEN + "New Loyalty Points: " + currentCustomer.loyaltyPoints + ANSI_RESET);
        }

        System.out.println(ANSI_GREEN + "\nTRANSACTION COMPLETE." + ANSI_RESET);
        System.out.println(ANSI_BOLD + "TOTAL PAID: PHP " + formatter.format(billTotal) + ANSI_RESET);
        System.out.println("Payment Method: " + (paymentChoice == 1 ? "Cash" : "Digital (" + paymentDetails + ")"));
        
        pause();
    }

    //============================
    // SALES REPORT
    //============================
    static void salesReport() {
        clearScreen();
        printTitle("SALES REPORT");
        System.out.println(ANSI_BLUE + "================ SALES SUMMARY ===============" + ANSI_RESET);
        System.out.println(ANSI_BOLD + ANSI_GREEN + "Total Sales to Date: " + ANSI_RESET + ANSI_YELLOW + "PHP " + formatter.format(totalSales) + ANSI_RESET);
        System.out.println(ANSI_BLUE + "==============================================" + ANSI_RESET);
        
        pause();
    }
    
    //============================
    // CUSTOMER MANAGER
    //============================
    static void customerMenu() {
        int choice;

        do {
            clearScreen();
            System.out.println(ANSI_BOLD + ANSI_PURPLE + "================ CUSTOMER MANAGER ================" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "1. Add Customer" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "2. View Customers" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "3. Search Customer" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "4. Update Customer" + ANSI_RESET);
            System.out.println(ANSI_PURPLE + "5. Back" + ANSI_RESET);
            System.out.print(ANSI_YELLOW + "Select: " + ANSI_RESET);
            
            try {
                choice = input.nextInt();
            } catch (InputMismatchException e) {
                choice = -1;
            }
            input.nextLine(); // Consume newline

            clearScreen();

            switch(choice) {
                case 1 -> addCustomer();
                case 2 -> viewCustomers();
                case 3 -> searchCustomer();
                case 4 -> updateCustomer();
                case 5 -> {
                    System.out.println(ANSI_CYAN + "Returning to main menu..." + ANSI_RESET);
                    try { Thread.sleep(500);} catch(Exception e){}
                }
                default -> System.out.println(ANSI_RED + "Invalid choice!" + ANSI_RESET);
            }

            if (choice != 5) {
                pause();
            }

        } while (choice != 5);
    }
    
    static void addCustomer() {
        System.out.println(ANSI_BOLD + ANSI_GREEN + "ADD NEW CUSTOMER" + ANSI_RESET);
        System.out.println("-------------------------");
        
        int id = nextCustomerId++;
        System.out.println("Generated Customer ID: " + ANSI_BOLD + id + ANSI_RESET);
        
        System.out.print("Enter Customer Name: ");
        String name = input.nextLine();
        
        System.out.print("Enter Phone Number: ");
        String phone = input.nextLine();
        
        customers.add(new Customer(id, name, phone, 0)); // Starts with 0 points
        System.out.println(ANSI_GREEN + "\nCustomer " + name + " added successfully with ID " + id + "!" + ANSI_RESET);
    }

    static void viewCustomers() {
        System.out.println(ANSI_BOLD + ANSI_CYAN + "CUSTOMER LIST" + ANSI_RESET);
        System.out.printf(ANSI_BOLD + ANSI_WHITE + "%-10s %-25s %-15s %-10s\n" + ANSI_RESET, "ID", "NAME", "PHONE", "POINTS");
        System.out.println(ANSI_CYAN + "------------------------------------------------------------" + ANSI_RESET);
        if (customers.isEmpty()) {
            System.out.println(ANSI_RED + "No customers registered." + ANSI_RESET);
            return;
        }
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    static void searchCustomer() {
        System.out.print("Enter Customer ID: ");
        int id;
        try {
            id = input.nextInt();
        } catch (InputMismatchException e) {
            System.out.println(ANSI_RED + "Invalid ID format." + ANSI_RESET);
            input.nextLine();
            return;
        }
        input.nextLine(); 
        
        Customer c = findCustomer(id);
        if (c == null) {
            System.out.println(ANSI_RED + "Customer Not Found." + ANSI_RESET);
        } else {
            System.out.println(ANSI_GREEN + "FOUND: " + ANSI_RESET + c.name + " | Phone: " + c.phone + " | Points: " + ANSI_BOLD + c.loyaltyPoints + ANSI_RESET);
        }
    }
    
    static Customer findCustomer(int id) {
        for (Customer c : customers) {
            if (c.id == id) return c;
        }
        return null;
    }
    
    static void updateCustomer() {
        System.out.print("Enter Customer ID to Update: ");
        int id;
        try {
            id = input.nextInt();
        } catch (InputMismatchException e) {
            System.out.println(ANSI_RED + "Invalid ID format." + ANSI_RESET);
            input.nextLine();
            return;
        }
        input.nextLine(); 
        
        Customer c = findCustomer(id);

        if (c == null) {
            System.out.println(ANSI_RED + "Customer Not Found." + ANSI_RESET);
            return;
        }
        
        System.out.println(ANSI_YELLOW + "Current Customer: " + c.name + " (Phone: " + c.phone + ", Points: " + c.loyaltyPoints + ")" + ANSI_RESET);
        System.out.println("Leave blank for Name/Phone, or enter negative number for Points, to skip update.");

        System.out.print("New Name (Current: " + c.name + "): ");
        String name = input.nextLine();
        if (!name.trim().isEmpty()) {
            c.name = name;
        }

        System.out.print("New Phone (Current: " + c.phone + "): ");
        String phone = input.nextLine();
        if (!phone.trim().isEmpty()) {
            c.phone = phone;
        }

        System.out.print("New Loyalty Points (Current: " + c.loyaltyPoints + "): ");
        try {
            int points = input.nextInt();
            if (points >= 0) {
                c.loyaltyPoints = points;
            } else {
                System.out.println(ANSI_CYAN + "Points update skipped." + ANSI_RESET);
            }
        } catch (InputMismatchException e) {
            System.out.println(ANSI_CYAN + "Points update skipped (Invalid input)." + ANSI_RESET);
        }
        input.nextLine(); // Consume newline

        System.out.println(ANSI_GREEN + "\nCustomer " + id + " Updated Successfully!" + ANSI_RESET);
    }
    
    //============================
    // USER/EMPLOYEE MANAGER (Admin Only)
    //============================
    static void userMenu() {
        if (!loggedInUser.role.equals("Admin")) {
            System.out.println(ANSI_RED + "ACCESS DENIED: Only Admins can access User Manager." + ANSI_RESET);
            try { Thread.sleep(1000);} catch(Exception e){}
            return;
        }
        
        int choice;

        do {
            clearScreen();
            System.out.println(ANSI_BOLD + ANSI_RED + "================ USER / EMPLOYEE MANAGER ================" + ANSI_RESET);
            System.out.println(ANSI_RED + "1. Add User" + ANSI_RESET);
            System.out.println(ANSI_RED + "2. View Users" + ANSI_RESET);
            System.out.println(ANSI_RED + "3. Update User Password/Role" + ANSI_RESET);
            System.out.println(ANSI_RED + "4. Delete User" + ANSI_RESET);
            System.out.println(ANSI_RED + "5. Back" + ANSI_RESET);
            System.out.print(ANSI_YELLOW + "Select: " + ANSI_RESET);
            
            try {
                choice = input.nextInt();
            } catch (InputMismatchException e) {
                choice = -1;
            }
            input.nextLine(); // Consume newline

            clearScreen();

            switch(choice) {
                case 1 -> addUser();
                case 2 -> viewUsers();
                case 3 -> updateUser();
                case 4 -> deleteUser();
                case 5 -> {
                    System.out.println(ANSI_CYAN + "Returning to main menu..." + ANSI_RESET);
                    try { Thread.sleep(500);} catch(Exception e){}
                }
                default -> System.out.println(ANSI_RED + "Invalid choice!" + ANSI_RESET);
            }

            if (choice != 5) {
                pause();
            }

        } while (choice != 5);
    }

    static void addUser() {
        System.out.println(ANSI_BOLD + ANSI_GREEN + "ADD NEW USER/EMPLOYEE" + ANSI_RESET);
        System.out.println("-------------------------");
        
        System.out.print("Enter Username: ");
        String username = input.nextLine();
        
        System.out.print("Enter Password: ");
        String password = input.nextLine();
        
        String role = "";
        while (!role.equalsIgnoreCase("Admin") && !role.equalsIgnoreCase("Employee")) {
            System.out.print("Enter Role (Admin/Employee): ");
            role = input.nextLine();
            if (!role.equalsIgnoreCase("Admin") && !role.equalsIgnoreCase("Employee")) {
                System.out.println(ANSI_RED + "Invalid role. Must be 'Admin' or 'Employee'." + ANSI_RESET);
            }
        }
        
        users.add(new User(username, password, role));
        System.out.println(ANSI_GREEN + "\nUser " + username + " added successfully with role " + role + "!" + ANSI_RESET);
    }
    
    static void viewUsers() {
        System.out.println(ANSI_BOLD + ANSI_CYAN + "USER LIST" + ANSI_RESET);
        System.out.printf(ANSI_BOLD + ANSI_WHITE + "%-15s %-10s\n" + ANSI_RESET, "USERNAME", "ROLE");
        System.out.println(ANSI_CYAN + "--------------------------" + ANSI_RESET);
        for (User u : users) {
            String roleColor = u.role.equals("Admin") ? ANSI_RED : ANSI_YELLOW;
            System.out.printf("%-15s " + roleColor + "%-10s" + ANSI_RESET + "\n", u.username, u.role);
        }
    }
    
    static User findUser(String username) {
        for (User u : users) {
            if (u.username.equals(username)) return u;
        }
        return null;
    }
    
    static void updateUser() {
        System.out.print("Enter Username to Update: ");
        String username = input.nextLine();
        
        User u = findUser(username);

        if (u == null) {
            System.out.println(ANSI_RED + "User Not Found." + ANSI_RESET);
            return;
        }
        
        System.out.println(ANSI_YELLOW + "Current User: " + u.username + " (Role: " + u.role + ")" + ANSI_RESET);
        System.out.println("Leave blank for Password/Role to skip update.");

        System.out.print("New Password (Leave blank for no change): ");
        String password = input.nextLine();
        if (!password.trim().isEmpty()) {
            u.password = password;
        }

        System.out.print("New Role (Admin/Employee - Leave blank for no change): ");
        String role = input.nextLine();
        if (!role.trim().isEmpty()) {
            if (role.equalsIgnoreCase("Admin") || role.equalsIgnoreCase("Employee")) {
                u.role = role;
            } else {
                System.out.println(ANSI_RED + "Invalid role. Role not updated." + ANSI_RESET);
            }
        }

        System.out.println(ANSI_GREEN + "\nUser " + username + " Updated Successfully!" + ANSI_RESET);
    }
    
    static void deleteUser() {
        System.out.print("Enter Username to Delete: ");
        String username = input.nextLine();
        
        User u = findUser(username);

        if (u == null) {
            System.out.println(ANSI_RED + "User Not Found." + ANSI_RESET);
            return;
        }

        if (u.username.equals(loggedInUser.username)) {
            System.out.println(ANSI_RED + "Cannot delete the currently logged-in user." + ANSI_RESET);
            return;
        }

        users.remove(u);
        System.out.println(ANSI_GREEN + "User " + u.username + " Deleted Successfully!" + ANSI_RESET);
    }
    
    //============================
    // SUPPLIER MANAGER (Admin Only)
    //============================
    static void supplierMenu() {
        if (!loggedInUser.role.equals("Admin")) {
            System.out.println(ANSI_RED + "ACCESS DENIED: Only Admins can access Supplier Manager." + ANSI_RESET);
            try { Thread.sleep(1000);} catch(Exception e){}
            return;
        }
        
        int choice;

        do {
            clearScreen();
            System.out.println(ANSI_BOLD + ANSI_BLUE + "================ SUPPLIER MANAGER ================" + ANSI_RESET);
            System.out.println(ANSI_BLUE + "1. Add Supplier" + ANSI_RESET);
            System.out.println(ANSI_BLUE + "2. View Suppliers" + ANSI_RESET);
            System.out.println(ANSI_BLUE + "3. Search Supplier" + ANSI_RESET);
            System.out.println(ANSI_BLUE + "4. Update Supplier" + ANSI_RESET);
            System.out.println(ANSI_BLUE + "5. Delete Supplier" + ANSI_RESET);
            System.out.println(ANSI_BLUE + "6. Back" + ANSI_RESET);
            System.out.print(ANSI_YELLOW + "Select: " + ANSI_RESET);
            
            try {
                choice = input.nextInt();
            } catch (InputMismatchException e) {
                choice = -1;
            }
            input.nextLine(); // Consume newline

            clearScreen();

            switch(choice) {
                case 1 -> addSupplier();
                case 2 -> viewSuppliers();
                case 3 -> searchSupplier();
                case 4 -> updateSupplier();
                case 5 -> deleteSupplier();
                case 6 -> {
                    System.out.println(ANSI_CYAN + "Returning to main menu..." + ANSI_RESET);
                    try { Thread.sleep(500);} catch(Exception e){}
                }
                default -> System.out.println(ANSI_RED + "Invalid choice!" + ANSI_RESET);
            }

            if (choice != 6) {
                pause();
            }

        } while (choice != 6);
    }

    static void addSupplier() {
        System.out.println(ANSI_BOLD + ANSI_GREEN + "ADD NEW SUPPLIER" + ANSI_RESET);
        System.out.println("-------------------------");
        
        int id = nextSupplierId++;
        System.out.println("Generated Supplier ID: " + ANSI_BOLD + id + ANSI_RESET);
        
        System.out.print("Enter Supplier Name: ");
        String name = input.nextLine();
        
        System.out.print("Enter Contact Person: ");
        String contactPerson = input.nextLine();
        
        System.out.print("Enter Phone Number: ");
        String phone = input.nextLine();
        
        suppliers.add(new Supplier(id, name, contactPerson, phone));
        System.out.println(ANSI_GREEN + "\nSupplier " + name + " added successfully with ID " + id + "!" + ANSI_RESET);
    }

    static void viewSuppliers() {
        System.out.println(ANSI_BOLD + ANSI_CYAN + "SUPPLIER LIST" + ANSI_RESET);
        System.out.printf(ANSI_BOLD + ANSI_WHITE + "%-10s %-25s %-20s %-15s\n" + ANSI_RESET, "ID", "NAME", "CONTACT PERSON", "PHONE");
        System.out.println(ANSI_CYAN + "----------------------------------------------------------------------" + ANSI_RESET);
        if (suppliers.isEmpty()) {
            System.out.println(ANSI_RED + "No suppliers registered." + ANSI_RESET);
            return;
        }
        for (Supplier s : suppliers) {
            System.out.printf("%-10d %-25s %-20s %-15s\n", s.id, s.name, s.contactPerson, s.phone);
        }
    }

    static Supplier findSupplier(int id) {
        for (Supplier s : suppliers) {
            if (s.id == id) return s;
        }
        return null;
    }
    
    static void searchSupplier() {
        System.out.print("Enter Supplier ID: ");
        int id;
        try {
            id = input.nextInt();
        } catch (InputMismatchException e) {
            System.out.println(ANSI_RED + "Invalid ID format." + ANSI_RESET);
            input.nextLine();
            return;
        }
        input.nextLine(); 
        
        Supplier s = findSupplier(id);
        if (s == null) {
            System.out.println(ANSI_RED + "Supplier Not Found." + ANSI_RESET);
        } else {
            System.out.println(ANSI_GREEN + "FOUND: " + ANSI_RESET + s.name + " | Contact: " + s.contactPerson + " | Phone: " + s.phone + ANSI_RESET);
        }
    }
    
    static void updateSupplier() {
        System.out.print("Enter Supplier ID to Update: ");
        int id;
        try {
            id = input.nextInt();
        } catch (InputMismatchException e) {
            System.out.println(ANSI_RED + "Invalid ID format." + ANSI_RESET);
            input.nextLine();
            return;
        }
        input.nextLine(); 
        
        Supplier s = findSupplier(id);

        if (s == null) {
            System.out.println(ANSI_RED + "Supplier Not Found." + ANSI_RESET);
            return;
        }
        
        System.out.println(ANSI_YELLOW + "Current Supplier: " + s.name + " (Contact: " + s.contactPerson + ", Phone: " + s.phone + ")" + ANSI_RESET);
        System.out.println("Leave blank for Name, Contact, or Phone to skip update.");

        System.out.print("New Name (Current: " + s.name + "): ");
        String name = input.nextLine();
        if (!name.trim().isEmpty()) {
            s.name = name;
        }

        System.out.print("New Contact Person (Current: " + s.contactPerson + "): ");
        String contactPerson = input.nextLine();
        if (!contactPerson.trim().isEmpty()) {
            s.contactPerson = contactPerson;
        }

        System.out.print("New Phone (Current: " + s.phone + "): ");
        String phone = input.nextLine();
        if (!phone.trim().isEmpty()) {
            s.phone = phone;
        }

        System.out.println(ANSI_GREEN + "\nSupplier " + id + " Updated Successfully!" + ANSI_RESET);
    }
    
    static void deleteSupplier() {
        System.out.print("Enter Supplier ID to Delete: ");
        int id;
        try {
            id = input.nextInt();
        } catch (InputMismatchException e) {
            System.out.println(ANSI_RED + "Invalid ID format." + ANSI_RESET);
            input.nextLine();
            return;
        }
        input.nextLine();
        
        Supplier s = findSupplier(id);

        if (s == null) {
            System.out.println(ANSI_RED + "Supplier Not Found." + ANSI_RESET);
            return;
        }

        suppliers.remove(s);
        System.out.println(ANSI_GREEN + "Supplier " + s.name + " Deleted Successfully!" + ANSI_RESET);
    }

    //============================
    // MAIN PROGRAM
    //============================
    public static void main(String[] args) {
        initializeData();

        while (loggedInUser == null) {
            if (!login()) {
                System.out.println(ANSI_RED + "Failed to log in. Try again." + ANSI_RESET);
            }
        }
        
        int option = 0;

        do {
            clearScreen();
            printTitle("MAIN MENU");
            printMenu();
            
            try {
                option = input.nextInt();
            } catch (InputMismatchException e) {
                option = -1;
            }
            input.nextLine(); // Consume newline

            // Determine the actual exit option based on role
            int exitOption = loggedInUser.role.equals("Admin") ? 7 : 5;

            switch(option) {
                case 1 -> inventoryMenu();
                case 2 -> billingSystem();
                case 3 -> salesReport();
                case 4 -> customerMenu();
                
                // Admin-only options or Exit
                case 5 -> {
                    if (loggedInUser.role.equals("Admin")) {
                        userMenu(); // Admin: User Manager
                    } else {
                        option = exitOption; // Employee: Exit
                    }
                }
                case 6 -> {
                    if (loggedInUser.role.equals("Admin")) {
                        supplierMenu(); // Admin: Supplier Manager
                    }
                    // For Employee, this case is not presented and acts as default/invalid
                }
                case 7 -> { 
                    if (loggedInUser.role.equals("Admin")) {
                        option = exitOption; // Admin: Exit
                    }
                    // For Employee, this case is not presented and acts as default/invalid
                }
                default -> {
                    if (option != exitOption) {
                        System.out.println(ANSI_RED + "Invalid option!" + ANSI_RESET);
                        pause();
                    }
                }
            }

        } while (option != (loggedInUser.role.equals("Admin") ? 7 : 5));

        // Exit Sequence
        clearScreen();
        System.out.println(ANSI_RED + "Exiting System..." + ANSI_RESET);
        loadingBar(40);
        System.out.println(ANSI_GREEN + "\nGoodbye, " + loggedInUser.username + "!" + ANSI_RESET);
        input.close();
    }
}
