class Car {
    // Instance variables
    String brand;
    double price;

    // Static variable
    static String company = "ABC Motors";

    // Method to display car details
    void display() {
        System.out.println("Company: " + company);
        System.out.println("Brand: " + brand);
        System.out.println("Price: ₹" + price);
        System.out.println();
    }

    public static void main(String[] args) {
        // Creating three car objects
        Car c1 = new Car();
        c1.brand = "Swift";
        c1.price = 700000;

        Car c2 = new Car();
        c2.brand = "Baleno";
        c2.price = 850000;

        Car c3 = new Car();
        c3.brand = "Brezza";
        c3.price = 1100000;

        // Displaying details
        c1.display();
        c2.display();
        c3.display();
    }
}