import java.util.*;

class Product {
    int id;
    String name;
    int quantity;
    double price;

    Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: Rs." + price);
        System.out.println("--------------------------");
    }
}

public class InventoryManagementSystem {

    static HashMap<Integer, Product> inventory = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    // Add Product
    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (inventory.containsKey(id)) {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        if (quantity < 0 || price < 0) {
            System.out.println("Quantity and price cannot be negative!");
            return;
        }

        Product p = new Product(id, name, quantity, price);
        inventory.put(id, p);

        System.out.println("Product added successfully!");
    }

    // View All Products
    static void viewProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty!");
            return;
        }

        System.out.println("\n===== INVENTORY DETAILS =====");

        for (Product p : inventory.values()) {
            p.display();
        }
    }

    // Search Product
    static void searchProduct() {
        System.out.print("Enter Product ID to search: ");
        int id = sc.nextInt();

        Product p = inventory.get(id);

        if (p != null) {
            System.out.println("Product Found!");
            p.display();
        } else {
            System.out.println("Product not found!");
        }
    }

    // Update Product
    static void updateProduct() {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();

        Product p = inventory.get(id);

        if (p != null) {
            System.out.print("Enter New Quantity: ");
            int quantity = sc.nextInt();

            System.out.print("Enter New Price: ");
            double price = sc.nextDouble();

            if (quantity < 0 || price < 0) {
                System.out.println("Invalid quantity or price!");
                return;
            }

            p.quantity = quantity;
            p.price = price;

            System.out.println("Product updated successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    // Delete Product
    static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();

        if (inventory.remove(id) != null) {
            System.out.println("Product deleted successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    // Calculate Total Inventory Value
    static void calculateTotalValue() {
        double total = 0;

        for (Product p : inventory.values()) {
            total += p.quantity * p.price;
        }

        System.out.println("Total Inventory Value: Rs." + total);
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   INVENTORY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Calculate Total Inventory Value");
            System.out.println("7. Exit");
            System.out.println("================================");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;

                case 2:
                    viewProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    updateProduct();
                    break;

                case 5:
                    deleteProduct();
                    break;

                case 6:
                    calculateTotalValue();
                    break;

                case 7:
                    System.out.println("Thank you for using Inventory Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}