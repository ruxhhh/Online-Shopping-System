package models;
import java.io.Serializable;

public class Product implements Serializable {
    private static final long serialVersionUID = 1L;
    private int productId;
    private String name;
    private String category;
    private double price;
    private int stock;
    private double rating;
    private double discount;

    public Product(int productId, String name, String category, double price, int stock, double rating) {

        try {
            if (productId <= 0) {
                throw new IllegalArgumentException("Product ID must be positive.");
            }
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Product name cannot be empty.");
            }
            if (category == null || category.trim().isEmpty()) {
                throw new IllegalArgumentException("Product category cannot be empty.");
            }
            if (price < 0) {
                throw new IllegalArgumentException("Price cannot be negative.");
            }
            if (stock < 0) {
                throw new IllegalArgumentException("Stock cannot be negative.");
            }
            if (rating < 0 || rating > 5) {
                throw new IllegalArgumentException("Rating must be between 0 and 5.");
            }
            this.productId = productId;
            this.name = name;
            this.category = category;
            this.price = price;
            this.stock = stock;
            this.rating = rating;
            this.discount = 0;

        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Product creation error: " + e.getMessage());
            this.productId = 0;
            this.name = "Unknown";
            this.category = "Unknown";
            this.price = 0;
            this.stock = 0;
            this.rating = 0;
            this.discount = 0;

        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while creating product.");
        }
    }

    public int getProductId() {
        try {
            return productId;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving product ID.");
            return -1;
        }
    }


    public String getName() {
        try {
            return name;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving product name.");
            return "";
        }
    }


    public String getCategory() {
        try {
            return category;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving category.");
            return "";
        }
    }


    public double getPrice() {
        try {
            return price;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving price.");
            return 0;
        }
    }


    public int getStock() {
        try {
            return stock;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving stock.");
            return 0;
        }
    }


    public double getRating() {
        try {
            return rating;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving rating.");
            return 0;
        }
    }


    public void setStock(int stock) {
        try {
            if (stock < 0) { throw new IllegalArgumentException("Stock cannot be negative."); }
            this.stock = stock;
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error updating stock: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error updating stock.");
        }
    }


    public void setPrice(double price) {
        try {
            if (price < 0) { throw new IllegalArgumentException("Price cannot be negative."); }
            this.price = price;
        } catch (IllegalArgumentException e) { System.out.println("⚠️ Error updating price: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error updating price.");

        }
    }

    public double getDiscount() {
        return discount;
    }


    public void setDiscount(double discount) {
        try {
            if (discount < 0 || discount > 100) {
                throw new IllegalArgumentException("Discount must be between 0 and 100.");
            }
            this.discount = discount;

        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error setting discount: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error setting discount.");
        }
    }

    public double getDiscountedPrice() {
        try {
            return price - (price * discount / 100);
        } catch (Exception e) {
            System.out.println("⚠️ Error calculating discounted price.");
            return price;
        }
    }

    @Override
    public String toString() {
        try {
            String safeName = (name != null) ? name : "Unknown";
            String safeCategory = (category != null) ? category : "Unknown";
            return "ID: " + productId +
                    " | " + safeName +
                    " | Category: " + safeCategory +
                    " | ₹" + price +
                    " | Stock: " + stock +
                    " | Rating: " + rating + "⭐";

        } catch (Exception e) {
            return "Product information unavailable.";
        }
    }
}

