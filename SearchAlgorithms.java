package algorithms;

import models.Product;

public class SearchAlgorithms {

    // Linear Search - Search product by name
    public static Product linearSearchByName(Product[] products, int size, String name) {

        try {
            if (products == null) {
                throw new IllegalArgumentException("Product array is null.");}
            if (size <= 0) {
                throw new IllegalArgumentException("Product list is empty."); }
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Search name cannot be empty."); }
            System.out.println("🔍 Searching for: " + name);
            for (int i = 0; i < size; i++) {
                if (products[i] == null) {
                    continue; // skip null products
                }
                if (products[i].getName() != null &&
                        products[i].getName().equalsIgnoreCase(name)) {
                    System.out.println("✅ Product found!");
                    return products[i];
                }
            }
            System.out.println("❌ Product not found!");
            return null;
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error during search.");
        }
        return null;
    }

    // Binary Search - Search product by ID (requires sorted array)
    public static Product binarySearchById(Product[] products, int size, int productId) {

        try {
            if (products == null) { throw new IllegalArgumentException("Product array is null."); }
            if (size <= 0) { throw new IllegalArgumentException("Product list is empty."); }
            if (productId < 0) { throw new IllegalArgumentException("Invalid product ID."); }
            System.out.println("\n🔍 Searching for Product ID: " + productId);
            int left = 0;
            int right = size - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (products[mid] == null) {
                    break;
                }
                if (products[mid].getProductId() == productId) {
                    System.out.println("✅ Product found!");
                    return products[mid];
                }
                if (products[mid].getProductId() < productId) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            System.out.println("❌ Product not found!");
            return null;
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error during binary search.");
        }
        return null;
    }

    // Search products by category
    public static void searchByCategory(Product[] products, int size, String category) {
        try {
            if (products == null) { throw new IllegalArgumentException("Product array is null."); }
            if (size <= 0) { throw new IllegalArgumentException("Product list is empty."); }
            if (category == null || category.trim().isEmpty()) { throw new IllegalArgumentException("Category cannot be empty."); }
            System.out.println("\n🔍 Products in category: " + category);
            System.out.println("═".repeat(80));
            boolean found = false;
            for (int i = 0; i < size; i++) {
                if (products[i] == null) {
                    continue;
                }
                if (products[i].getCategory() != null &&
                        products[i].getCategory().equalsIgnoreCase(category)) {

                    System.out.println(products[i]);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("❌ No products found in this category!");
            }
            System.out.println("═".repeat(80));
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error during category search.");
        }
    }

    // Search products within price range
    public static void searchByPriceRange(Product[] products, int size, double minPrice, double maxPrice) {
        try {
            if (products == null) {
                throw new IllegalArgumentException("Product array is null."); }
            if (size <= 0) {
                throw new IllegalArgumentException("Product list is empty."); }
            if (minPrice < 0 || maxPrice < 0) {
                throw new IllegalArgumentException("Price cannot be negative."); }
            if (minPrice > maxPrice) {
                throw new IllegalArgumentException("Minimum price cannot be greater than maximum price."); }
            System.out.println("\n🔍 Products between ₹" + minPrice + " - ₹" + maxPrice);
            System.out.println("═".repeat(80));
            boolean found = false;
            for (int i = 0; i < size; i++) {
                if (products[i] == null) {
                    continue;
                }
                if (products[i].getPrice() >= minPrice &&
                        products[i].getPrice() <= maxPrice) {
                    System.out.println(products[i]);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("❌ No products found in this price range!");
            }
            System.out.println("═".repeat(80));
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error during price range search.");
        }
    }
}

