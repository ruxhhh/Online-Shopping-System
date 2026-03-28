
package models;
import java.io.Serializable;


public class Customer implements Serializable {
    private static final long serialVersionUID = 1L; //help in loading
    private int customerId;
    private String name;
    private String email;
    private String address;
    private String phone;


    public Customer(int customerId, String name, String email, String address, String phone) {
        try {

            if (customerId <= 0) { throw new IllegalArgumentException("Customer ID must be positive.");}
            if (name == null || name.trim().isEmpty()) { throw new IllegalArgumentException("Customer name cannot be empty.");}
            if (email == null || email.trim().isEmpty()) { throw new IllegalArgumentException("Email cannot be empty."); }
            if (phone == null || phone.trim().isEmpty()) { throw new IllegalArgumentException("Phone number cannot be empty.");}
            this.customerId = customerId;
            this.name = name;
            this.email = email;
            this.address = address;
            this.phone = phone;

        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Customer creation error: " + e.getMessage());
            this.customerId = 0;
            this.name = "Unknown";
            this.email = "Unknown";
            this.address = "Unknown";
            this.phone = "Unknown";
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while creating customer.");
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

    public String getName() {
        try {
            return name;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving name.");
            return "";
        }
    }

    public String getEmail() {
        try {
            return email;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving email.");
            return "";
        }
    }

    public String getAddress() {
        try {
            return address;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving address.");
            return "";
        }
    }

    public String getPhone() {
        try {
            return phone;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving phone number.");
            return "";
        }
    }

    @Override
    public String toString() {
        try {
            String customerName = (name != null) ? name : "Unknown";
            String customerEmail = (email != null) ? email : "Unknown";
            String customerPhone = (phone != null) ? phone : "Unknown";
            return "Customer: " + customerName +
                    " | Email: " + customerEmail +
                    " | Phone: " + customerPhone;

        } catch (Exception e) {
            return "Customer information unavailable.";
        }
    }
}
