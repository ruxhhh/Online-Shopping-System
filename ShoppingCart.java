package datastructures;

import models.Product;

public class ShoppingCart {

    // Node class for linked list
    private class CartNode {
        Product product;
        int quantity;
        CartNode next;

        CartNode(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
            this.next = null;
        }
    }

    private CartNode head;
    private int itemCount;

    public ShoppingCart() {
        try {
            this.head = null;
            this.itemCount = 0;
        } catch (Exception e) {
            System.out.println("⚠️ Error initializing ShoppingCart: " + e.getMessage());
        }
    }

    // Add item to cart
    public void addItem(Product product, int quantity) {
        try {
            if (product == null) { throw new IllegalArgumentException("Product cannot be null."); }
            if (quantity <= 0) {throw new IllegalArgumentException("Quantity must be greater than 0.");}

            // Check if product already exists
            CartNode current = head;
            while (current != null) {
                if (current.product != null &&
                        current.product.getProductId() == product.getProductId()) {
                    current.quantity += quantity;
                    if (product.getName() != null) {
                        System.out.println("✅ Updated quantity: " + product.getName() + " (x" + current.quantity + ")");
                    } else {
                        System.out.println("✅ Updated product quantity.");
                    }
                    return;
                }
                current = current.next;
            }
            // Add new item
            CartNode newNode = new CartNode(product, quantity);
            newNode.next = head;
            head = newNode;
            itemCount++;

            if (product.getName() != null) {
                System.out.println("✅ Added to cart: " + product.getName() + " (x" + quantity + ")");
            } else {
                System.out.println("✅ Product added to cart.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while adding item to cart.");
        }
    }


    // Remove item from cart
    public boolean removeItem(int productId) {
        try {
            if (head == null) {
                System.out.println("❌ Cart is empty!");
                return false;
            }
            // If first node
            if (head.product != null && head.product.getProductId() == productId) {

                if (head.product.getName() != null) {
                    System.out.println("✅ Removed: " + head.product.getName());
                }
                head = head.next;
                itemCount--;
                return true;
            }
            // Search and remove
            CartNode current = head;
            while (current.next != null) {
                if (current.next.product != null &&
                        current.next.product.getProductId() == productId) {

                    if (current.next.product.getName() != null) {
                        System.out.println("✅ Removed: " + current.next.product.getName());
                    }
                    current.next = current.next.next;
                    itemCount--;
                    return true;
                }
                current = current.next;
            }
            System.out.println("❌ Product not found in cart!");
            return false;

        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while removing item.");
            return false;
        }
    }

    // Display cart
    public void displayCart() {
        try {
            System.out.println("\n🛒 SHOPPING CART:");
            System.out.println("═".repeat(80));
            if (head == null) {
                System.out.println("Cart is empty!");
            } else {
                CartNode current = head;
                double total = 0;
                while (current != null) {
                    if (current.product != null) {
                        double itemTotal = current.product.getPrice() * current.quantity;
                        System.out.println(
                                current.product.getName() +
                                        " | Qty: " + current.quantity +
                                        " | Price: ₹" + current.product.getPrice() +
                                        " | Subtotal: ₹" + itemTotal
                        );
                        total += itemTotal;
                    }
                    current = current.next;
                }
                System.out.println("─".repeat(80));
                System.out.println("TOTAL: ₹" + total);
            }
            System.out.println("═".repeat(80));
        } catch (Exception e) {
            System.out.println("⚠️ Error displaying shopping cart.");
        }
    }

    // Calculate total
    public double getTotal() {
        try {
            double total = 0;
            CartNode current = head;
            while (current != null) {
                if (current.product != null) {
                    total += current.product.getPrice() * current.quantity;
                }
                current = current.next;
            }
            return total;

        } catch (Exception e) {
            System.out.println("⚠️ Error calculating total.");
            return 0;
        }
    }

    // Get cart details as string
    public String getCartDetails() {
        try {
            StringBuilder details = new StringBuilder();
            CartNode current = head;
            while (current != null) {
                if (current.product != null) {
                    details.append(current.product.getName())
                            .append("(x")
                            .append(current.quantity)
                            .append("), ");

                }
                current = current.next;
            }
            return details.toString();

        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving cart details.");
            return "";
        }
    }


    // Clear cart
    public void clearCart() {
        try {
            head = null;
            itemCount = 0;
            System.out.println("✅ Cart cleared!");
        } catch (Exception e) {
            System.out.println("⚠️ Error clearing cart.");
        }
    }

    // Check if cart empty
    public boolean isEmpty() {
        try {
            return head == null;
        } catch (Exception e) {
            System.out.println("⚠️ Error checking cart status.");
            return true;
        }
    }
}

