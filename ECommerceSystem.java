package system;

import datastructures.*;
import algorithms.*;
import models.*;
import java.util.ArrayList;
import system.FileManager;
import java.util.Scanner;

public class ECommerceSystem {

    private ProductArray productCatalog;
    private ShoppingCart cart;
    private CartHistory history;
    private OrderQueue orderQueue;
    private Scanner scanner;
    private int orderCounter;
    private Customer currentCustomer;
    private ArrayList<Product> productList;
    private ArrayList<Order> orderList;

    public ECommerceSystem() {
        try {
            productCatalog = new ProductArray(50);
            cart = new ShoppingCart();
            history = new CartHistory();
            orderQueue = new OrderQueue();
            scanner = new Scanner(System.in);
            orderCounter = 1000;

            productList = FileManager.loadProducts();
            orderList = FileManager.loadOrders();

            for(Product p : productList){
                productCatalog.addProduct(p);
            }
            if(productList.isEmpty()){
                loadSampleProducts();
            }
            currentCustomer = new Customer(
                    1,
                    "Demo User",
                    "demo@shop.com",
                    "123 Main St",
                    "9876543210"
            );
        } catch(Exception e) {
            System.out.println("⚠️ System initialization error: " + e.getMessage());
        }
    }

    private void loadSampleProducts() {
        Product p;

        // Electronics
        p = new Product(101, "Samsung Galaxy S23", "Electronics", 79999, 15, 4.5);
        productCatalog.addProduct(p);
        productList.add(p);

        p = new Product(102, "iPhone 15 Pro", "Electronics", 134900, 10, 4.8);
        productCatalog.addProduct(p);
        productList.add(p);

        p = new Product(103, "Sony WH-1000XM5", "Electronics", 29990, 25, 4.7);
        productCatalog.addProduct(p);
        productList.add(p);

        p = new Product(104, "MacBook Air M2", "Electronics", 114900, 8, 4.9);
        productCatalog.addProduct(p);
        productList.add(p);

        p = new Product(105, "iPad Pro 12.9", "Electronics", 109900, 12, 4.6);
        productCatalog.addProduct(p);
        productList.add(p);

        // Clothing
        p = new Product(201, "Levi's Jeans", "Clothing", 3499, 50, 4.3);
        productCatalog.addProduct(p);
        productList.add(p);

        p = new Product(202, "Nike T-Shirt", "Clothing", 1299, 100, 4.2);
        productCatalog.addProduct(p);
        productList.add(p);

        p = new Product(203, "Adidas Shoes", "Clothing", 5999, 30, 4.5);
        productCatalog.addProduct(p);
        productList.add(p);

        p = new Product(204, "Puma Jacket", "Clothing", 4599, 20, 4.1);
        productCatalog.addProduct(p);
        productList.add(p);

        // Books
        p = new Product(301, "Harry Potter Set", "Books", 2499, 40, 4.9);
        productCatalog.addProduct(p);
        productList.add(p);

        p = new Product(302, "Data Structures Book", "Books", 899, 60, 4.6);
        productCatalog.addProduct(p);
        productList.add(p);

        p = new Product(303, "The Alchemist", "Books", 350, 80, 4.8);
        productCatalog.addProduct(p);
        productList.add(p);


        // Save to file
        FileManager.saveProducts(productList);
    }

    public void start() {
        try {
            System.out.println("\n");
            System.out.println("╔═══════════════════════════════════════════════════════════════╗");
            System.out.println("║                                                               ║");
            System.out.println("║           🛒 WELCOME TO ONLINE SHOPPING SYSTEM 🛒              ");
            System.out.println("║                                                               ║");
            System.out.println("║         Advanced E-Commerce with Data Structures              ║");
            System.out.println("║                                                               ║");
            System.out.println("╚═══════════════════════════════════════════════════════════════╝");
            System.out.println("Welcome, " + currentCustomer.getName() + "!");

            boolean running = true;
            while (running) {
                displayMainMenu();
                int choice = getIntInput("Enter your choice: ");
                switch (choice) {
                    case 1:
                        browseProducts();
                        break;
                    case 2:
                        searchProducts();
                        break;
                    case 3:
                        sortProducts();
                        break;
                    case 4:
                        manageCart();
                        break;
                    case 5:
                        checkout();
                        break;
                    case 6:
                        viewOrders();
                        break;
                    case 7:
                        processOrders();
                        break;
                    case 8:
                        viewHistory();
                        break;
                    case 9:
                        System.out.println("\n👋 Thank you for shopping with us!");
                        running = false;
                        break;
                    default:
                        System.out.println("❌ Invalid choice!");
                }
            }
        } catch(Exception e) {
            System.out.println("⚠️ System runtime error: " + e.getMessage());
        }
    }


    private void displayMainMenu() {
        System.out.println("\n╔════════════════ MAIN MENU ════════════════╗");
        System.out.println("║                                           ║");
        System.out.println("║  1. 📦 Browse All Products                ║");
        System.out.println("║  2. 🔍 Search Products                    ║");
        System.out.println("║  3. 🔄 Sort Products                      ║");
        System.out.println("║  4. 🛒 Manage Shopping Cart               ║");
        System.out.println("║  5. 💳 Checkout                           ║");
        System.out.println("║  6. 📋 View Order Queue                   ║");
        System.out.println("║  7. ⚙️  Process Orders                    ║");
        System.out.println("║  8. 📜 View Cart History                  ║");
        System.out.println("║  9. 🚪 Exit                               ║");
        System.out.println("║                                           ║");
        System.out.println("╚═══════════════════════════════════════════╝");
    }

    private void browseProducts() {
        productCatalog.displayProducts();
    }

    private void searchProducts() {
        System.out.println("\n╔════════ SEARCH OPTIONS ════════╗");
        System.out.println("║ 1. Search by Name              ║");
        System.out.println("║ 2. Search by ID (Binary)       ║");
        System.out.println("║ 3. Search by Category          ║");
        System.out.println("║ 4. Search by Price Range       ║");
        System.out.println("╚════════════════════════════════╝");

        int choice = getIntInput("Choose search type: ");
        Product[] products = productCatalog.getProducts();
        int size = productCatalog.getSize();

        switch (choice) {
            case 1:
                System.out.print("Enter product name: ");
                String name = scanner.nextLine();
                Product found = SearchAlgorithms.linearSearchByName(products, size, name);
                if (found != null) {
                    System.out.println(found);
                }
                break;

            case 2:
                // First sort by ID for binary search
                SortingAlgorithms.quickSortByIdWrapper(products, size);
                int id = getIntInput("Enter product ID: ");
                found = SearchAlgorithms.binarySearchById(products, size, id);
                if (found != null) {
                    System.out.println(found);
                }
                break;

            case 3:
                System.out.print("Enter category (Electronics/Clothing/Books/Home): ");
                String category = scanner.nextLine();
                SearchAlgorithms.searchByCategory(products, size, category);
                break;

            case 4:
                double min = getDoubleInput("Enter minimum price: ");
                double max = getDoubleInput("Enter maximum price: ");
                SearchAlgorithms.searchByPriceRange(products, size, min, max);
                break;

            default:
                System.out.println("❌ Invalid choice!");
        }
    }

    private void sortProducts() {
        System.out.println("\n╔════════ SORT OPTIONS ════════╗");
        System.out.println("║ 1. Sort by Price (Bubble)    ║");
        System.out.println("║ 2. Sort by Rating (Selection)║");
        System.out.println("║ 3. Sort by Name (Insertion)  ║");
        System.out.println("║ 4. Sort by ID (Quick Sort)   ║");
        System.out.println("╚══════════════════════════════╝");

        int choice = getIntInput("Choose sorting type: ");
        Product[] products = productCatalog.getProducts();
        int size = productCatalog.getSize();

        switch (choice) {
            case 1:
                SortingAlgorithms.bubbleSortByPrice(products, size);
                break;
            case 2:
                SortingAlgorithms.selectionSortByRating(products, size);
                break;
            case 3:
                SortingAlgorithms.insertionSortByName(products, size);
                break;
            case 4:
                SortingAlgorithms.quickSortByIdWrapper(products, size);
                break;
            default:
                System.out.println("❌ Invalid choice!");
                return;
        }

        // Display sorted products
        System.out.println("\n📦 SORTED PRODUCTS:");
        System.out.println("═".repeat(80));
        for (int i = 0; i < size; i++) {
            System.out.println(products[i]);
        }
        System.out.println("═".repeat(80));
    }

    private void manageCart() {
        while (true) {
            System.out.println("\n╔════════ CART OPTIONS ════════╗");
            System.out.println("║ 1. Add Item to Cart          ║");
            System.out.println("║ 2. Remove Item from Cart     ║");
            System.out.println("║ 3. View Cart                 ║");
            System.out.println("║ 4. Clear Cart                ║");
            System.out.println("║ 5. Back to Main Menu         ║");
            System.out.println("╚══════════════════════════════╝");

            int choice = getIntInput("Choose option: ");

            switch (choice) {
                case 1:
                    addItemToCart();
                    break;
                case 2:
                    removeItemFromCart();
                    break;
                case 3:
                    cart.displayCart();
                    break;
                case 4:
                    cart.clearCart();
                    history.push("Cleared entire cart");
                    break;
                case 5:
                    return;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

    private void addItemToCart() {
        int productId = getIntInput("Enter product ID to add: ");

        // Find product
        Product product = null;
        for (int i = 0; i < productCatalog.getSize(); i++) {
            Product p = productCatalog.getProduct(i);
            if (p.getProductId() == productId) {
                product = p;
                break;
            }
        }

        if (product == null) {
            System.out.println("❌ Product not found!");
            return;
        }

        int quantity = getIntInput("Enter quantity: ");

        if (quantity > product.getStock()) {
            System.out.println("❌ Insufficient stock! Available: " + product.getStock());
            return;
        }

        cart.addItem(product, quantity);
        history.push("Added: " + product.getName() + " (x" + quantity + ")");
    }

    private void removeItemFromCart() {
        int productId = getIntInput("Enter product ID to remove: ");
        if (cart.removeItem(productId)) {
            history.push("Removed product ID: " + productId);
        }
    }

    private void checkout() {
        try {
            if (cart.isEmpty()) {
                System.out.println("❌ Cart is empty! Add items before checkout.");
                return;
            }
            cart.displayCart();
            double total = cart.getTotal();
            String details = cart.getCartDetails();
            String date = java.time.LocalDate.now().toString();
            Order order = new Order(
                    orderCounter++,
                    currentCustomer.getCustomerId(),
                    details,
                    total,
                    date
            );
            orderQueue.enqueue(order);
            orderList.add(order);
            FileManager.saveOrders(orderList);

            System.out.println("✅ Order placed successfully!");
            System.out.println(order);

            cart.clearCart();
            history.push("Completed checkout - Order #" + (orderCounter - 1));

        } catch(Exception e) {
            System.out.println("⚠️ Error during checkout: " + e.getMessage());
        }
    }

    private void viewOrders() {
        orderQueue.displayQueue();
    }

    private void processOrders() {
        try {
            System.out.println("\n⚙️ Processing next order...");
            Order order = orderQueue.dequeue();
            if (order != null) {
                order.setStatus("Delivered");
                System.out.println("✅ Order processed and delivered!");
                System.out.println(order);
            }
        } catch(Exception e) {
            System.out.println("⚠️ Error processing order.");
        }
    }

    private void viewHistory() {
        history.displayHistory();
    }

    private int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Invalid input! " + prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Clear buffer
        return value;
    }

    private double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Invalid input! " + prompt);
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // Clear buffer
        return value;
    }
}