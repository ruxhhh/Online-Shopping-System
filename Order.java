package models;
import java.io.Serializable;

public class Order implements Serializable {

    private static final long serialVersionUID = 1L;
    private int orderId;
    private int customerId;
    private String productDetails;
    private double totalAmount;
    private String status;
    private String orderDate;

    public Order(int orderId, int customerId, String productDetails, double totalAmount, String orderDate) {

        try {
            if (orderId <= 0) { throw new IllegalArgumentException("Order ID must be positive."); }
            if (customerId <= 0) { throw new IllegalArgumentException("Customer ID must be positive."); }
            if (productDetails == null || productDetails.trim().isEmpty()) { throw new IllegalArgumentException("Product details cannot be empty."); }
            if (totalAmount < 0) { throw new IllegalArgumentException("Total amount cannot be negative."); }
            if (orderDate == null || orderDate.trim().isEmpty()) { throw new IllegalArgumentException("Order date cannot be empty."); }
            this.orderId = orderId;
            this.customerId = customerId;
            this.productDetails = productDetails;
            this.totalAmount = totalAmount;
            this.status = "Pending";
            this.orderDate = orderDate;

        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Order creation error: " + e.getMessage());
            this.orderId = 0;
            this.customerId = 0;
            this.productDetails = "Unknown";
            this.totalAmount = 0;
            this.status = "Invalid";
            this.orderDate = "Unknown";

        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while creating order.");
        }
    }

    public int getOrderId() {
        try {
            return orderId;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving order ID.");
            return -1;
        }
    }

    public int getCustomerId() {
        try {
            return customerId;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving customer ID.");
            return -1;
        }
    }

    public String getProductDetails() {
        try {
            return productDetails;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving product details.");
            return "";
        }
    }

    public double getTotalAmount() {
        try {
            return totalAmount;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving order amount.");
            return 0;
        }
    }

    public String getStatus() {
        try {
            return status;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving order status.");
            return "Unknown";
        }
    }

    public String getOrderDate() {
        try {
            return orderDate;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving order date.");
            return "Unknown";
        }
    }

    public void setStatus(String status) {
        try {
            if (status == null || status.trim().isEmpty()) { throw new IllegalArgumentException("Order status cannot be empty."); }
            this.status = status;

        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error updating order status: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error updating order status.");

        }
    }

    @Override
    public String toString() {
        try {

            String safeStatus = (status != null) ? status : "Unknown";
            String safeDate = (orderDate != null) ? orderDate : "Unknown";
            return "Order #" + orderId +
                    " | Customer ID: " + customerId +
                    " | Amount: ₹" + totalAmount +
                    " | Status: " + safeStatus +
                    " | Date: " + safeDate;

        } catch (Exception e) {
            return "Order information unavailable.";
        }
    }
}

