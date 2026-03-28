
package datastructures;
import models.Product;

public class ProductArray {

    private Product[] products;
    private int size;
    private int capacity;

    public ProductArray(int capacity) {
        try {
            if (capacity <= 0) { throw new IllegalArgumentException("Capacity must be greater than 0."); }
            this.capacity = capacity;
            this.products = new Product[capacity];
            this.size = 0;

        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
            this.capacity = 10;
            this.products = new Product[10];
            this.size = 0;
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error initializing product catalog.");
        }
    }

    // Add product to catalog
    public boolean addProduct(Product product) {
        try {
            if (product == null) { throw new IllegalArgumentException("Product cannot be null."); }
            if (size >= capacity) {
                System.out.println("❌ Catalog is full!");
                return false;
            }
            products[size] = product;
            size++;
            if (product.getName() != null) {
                System.out.println("✅ Product added: " + product.getName());
            } else {
                System.out.println("✅ Product added successfully.");
            }
            return true;

        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while adding product.");
            return false;
        }
    }

    // Get product by index
    public Product getProduct(int index) {
        try {
            if (index < 0 || index >= size) {
                System.out.println("⚠️ Invalid product index.");
                return null;
            }
            return products[index];
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving product.");
            return null;
        }
    }

    // Display all products
    public void displayProducts() {
        try {
            System.out.println("\n📦 PRODUCT CATALOG:");
            System.out.println("═".repeat(80));
            if (size == 0) {
                System.out.println("No products available.");
            } else {
                for (int i = 0; i < size; i++) {
                    if (products[i] != null) {
                        System.out.println(products[i]);
                    } else {
                        System.out.println("(Unknown Product)");
                    }
                }
            }
            System.out.println("═".repeat(80));
        } catch (Exception e) {
            System.out.println("⚠️ Error displaying products.");
        }
    }

    // Get products array (for sorting)
    public Product[] getProducts() {
        try {
            Product[] result = new Product[size];
            for (int i = 0; i < size; i++) {
                if (products[i] != null) {
                    result[i] = products[i];
                }
            }
            return result;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving products array.");
            return new Product[0];
        }
    }
    // Get current size
    public int getSize() {
        try {
            return size;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving catalog size.");
            return 0;
        }
    }
}

