package system;

import models.Product;
import models.Order;
import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private static final String PRODUCT_FILE = "products.csv";
    private static final String ORDER_FILE = "orders.csv";

    // SAVE PRODUCTS TO CSV
    public static void saveProducts(ArrayList<Product> products) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PRODUCT_FILE))) {
            writer.println("productId,name,category,price,stock,rating,discount");
            for (Product p : products) {
                writer.println(
                        p.getProductId() + "," +
                                p.getName() + "," +
                                p.getCategory() + "," +
                                p.getPrice() + "," +
                                p.getStock() + "," +
                                p.getRating() + "," +
                                p.getDiscount()
                );
            }
        } catch (Exception e) {
            System.out.println("⚠ Error saving products: " + e.getMessage());
        }
    }

    // LOAD PRODUCTS FROM CSV
    public static ArrayList<Product> loadProducts() {
        ArrayList<Product> products = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(PRODUCT_FILE))) {
            String line;
            reader.readLine(); // skip header
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String category = data[2];
                double price = Double.parseDouble(data[3]);
                int stock = Integer.parseInt(data[4]);
                double rating = Double.parseDouble(data[5]);
                double discount = Double.parseDouble(data[6]);
                Product p = new Product(id, name, category, price, stock, rating);
                p.setDiscount(discount);
                products.add(p);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No product file found. Creating new catalog.");
        } catch (Exception e) {
            System.out.println("⚠ Error loading products: " + e.getMessage());
        }
        return products;
    }

    // SAVE ORDERS TO CSV
    public static void saveOrders(ArrayList<Order> orders) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(ORDER_FILE))) {
            writer.println("orderId,customerId,productDetails,totalAmount,status,date");
            for (Order o : orders) {
                writer.println(
                        o.getOrderId() + "," +
                                o.getCustomerId() + "," +
                                o.getProductDetails() + "," +
                                o.getTotalAmount() + "," +
                                o.getStatus() + "," +
                                o.getOrderDate()
                );
            }
        } catch (Exception e) {
            System.out.println("⚠ Error saving orders: " + e.getMessage());
        }
    }

    // LOAD ORDERS FROM CSV
    public static ArrayList<Order> loadOrders() {
        ArrayList<Order> orders = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(ORDER_FILE))) {
            String line;
            reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                int orderId = Integer.parseInt(data[0]);
                int customerId = Integer.parseInt(data[1]);
                String productDetails = data[2];
                double amount = Double.parseDouble(data[3]);
                String status = data[4];
                String date = data[5];

                Order order = new Order(orderId, customerId, productDetails, amount, date);
                order.setStatus(status);

                orders.add(order);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No orders file found.");
        } catch (Exception e) {
            System.out.println("⚠ Error loading orders: " + e.getMessage());
        }
        return orders;
    }
}
