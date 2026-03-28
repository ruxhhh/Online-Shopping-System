package algorithms;
import models.Product;

public class SortingAlgorithms {
    // Bubble Sort - Sort by price
    public static void bubbleSortByPrice(Product[] products, int size) {
        try {
            if (products == null) { throw new IllegalArgumentException("Product array is null."); }
            if (size <= 0) { throw new IllegalArgumentException("Product list is empty."); }
            System.out.println("\n🔄 Sorting products by price (Bubble Sort)...");
            for (int i = 0; i < size - 1; i++) {
                for (int j = 0; j < size - i - 1; j++) {
                    if (products[j] == null || products[j + 1] == null) {
                        continue;
                    }
                    if (products[j].getPrice() > products[j + 1].getPrice()) {
                        Product temp = products[j];
                        products[j] = products[j + 1];
                        products[j + 1] = temp;
                    }
                }
            }
            System.out.println("✅ Products sorted by price!");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error during bubble sort.");
        }
    }

    // Selection Sort - Sort by rating
    public static void selectionSortByRating(Product[] products, int size) {
        try {
            if (products == null) { throw new IllegalArgumentException("Product array is null."); }
            if (size <= 0) { throw new IllegalArgumentException("Product list is empty."); }
            System.out.println("\n🔄 Sorting products by rating (Selection Sort)...");
            for (int i = 0; i < size - 1; i++) {
                int maxIndex = i;
                for (int j = i + 1; j < size; j++) {
                    if (products[j] == null || products[maxIndex] == null) {
                        continue;
                    }
                    if (products[j].getRating() > products[maxIndex].getRating()) {
                        maxIndex = j;
                    }
                }
                Product temp = products[i];
                products[i] = products[maxIndex];
                products[maxIndex] = temp;
            }
            System.out.println("✅ Products sorted by rating!");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error during selection sort.");
        }
    }

    // Insertion Sort - Sort by name
    public static void insertionSortByName(Product[] products, int size) {
        try {
            if (products == null) { throw new IllegalArgumentException("Product array is null."); }
            if (size <= 0) { throw new IllegalArgumentException("Product list is empty."); }
            System.out.println("\n🔄 Sorting products by name (Insertion Sort)...");
            for (int i = 1; i < size; i++) {
                if (products[i] == null) {
                    continue;
                }
                Product key = products[i];
                int j = i - 1;
                while (j >= 0 &&
                        products[j] != null &&
                        products[j].getName() != null &&
                        key.getName() != null &&
                        products[j].getName().compareToIgnoreCase(key.getName()) > 0) {
                    products[j + 1] = products[j];
                    j--;
                }
                products[j + 1] = key;
            }
            System.out.println("✅ Products sorted by name!");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error during insertion sort.");
        }
    }

    // Quick Sort - Sort by product ID
    public static void quickSortById(Product[] products, int si, int ei) {
        try {
            if (products == null) {
                throw new IllegalArgumentException("Product array is null.");
            }
            if (si < ei) {
                int pi = partition(products, si, ei);
                quickSortById(products, si, pi - 1);
                quickSortById(products, pi + 1, ei);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error during quick sort.");
        }
    }
    public static int partition(Product[] products, int si, int ei) {
        try {
            if (products[si] == null) { throw new IllegalArgumentException("Pivot product is null."); }
            int pivot = products[si].getProductId();
            int i = si;
            int j = ei + 1;
            do {
                do { i++; }
                while (i <= ei &&
                        products[i] != null &&
                        products[i].getProductId() < pivot);
                do { j--; }
                while (products[j] != null &&
                        products[j].getProductId() > pivot);
                if (i < j) { swap(products, i, j); }
            } while (i < j);
            swap(products, si, j);
            return j;
        } catch (Exception e) {
            System.out.println("⚠️ Error during partition: " + e.getMessage());
            return si;
        }
    }
    public static void swap(Product[] products, int i, int j) {
        try {
            if (products == null) { throw new IllegalArgumentException("Product array is null."); }
            Product temp = products[i];
            products[i] = products[j];
            products[j] = temp;
        } catch (Exception e) {
            System.out.println("⚠️ Swap error: " + e.getMessage());
        }
    }

    public static void quickSortByIdWrapper(Product[] products, int size) {
        try {
            if (products == null) { throw new IllegalArgumentException("Product array is null."); }
            if (size <= 0) {
                throw new IllegalArgumentException("Product list is empty.");
            }
            System.out.println("\n🔄 Sorting products by ID (Quick Sort)...");
            quickSortById(products, 0, size - 1);
            System.out.println("✅ Products sorted by ID!");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error during quick sort wrapper.");
        }
    }
}

