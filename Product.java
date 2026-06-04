class Product {
    // Instance variables
    int productId;
    String productName;

    // Static variable
    static int totalProducts = 0;

    // Constructor
    Product(int id, String name) {
        productId = id;
        productName = name;
        totalProducts++; // Increase count whenever an object is created
    }

    // Method to display product details
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println();
    }

    public static void main(String[] args) {
        // Creating product objects
        Product p1 = new Product(101, "Laptop");
        Product p2 = new Product(102, "Mobile");
        Product p3 = new Product(103, "Headphones");

        // Displaying product details
        p1.display();
        p2.display();
        p3.display();

        // Displaying total products created
        System.out.println("Total Products Created: " + Product.totalProducts);
    }
}