
package system;

public class Main {

    public static void main(String[] args) {

        try {
            System.out.println("==============================================");
            System.out.println("   🛒 Starting E-Commerce Shopping System");
            System.out.println("==============================================");
             ECommerceSystem system = new ECommerceSystem();
            system.start();
        } catch (Exception e) {
            System.out.println("⚠️ Critical system error occurred.");
            System.out. println("Error: " + e.getMessage());
        } finally {
            System.out.println("\nSystem terminated safely.");
        }
    }
}
