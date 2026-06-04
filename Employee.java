class Employee {
    // Instance variable
    String employeeName;

    // Static variable
    static int count = 0;

    // Constructor
    Employee(String name) {
        employeeName = name;
        count++; // Increment count when an object is created
    }

    // Method to display employee details
    void display() {
        System.out.println("Employee Name: " + employeeName);
    }

    public static void main(String[] args) {
        // Creating employee objects
        Employee e1 = new Employee("Arun");
        Employee e2 = new Employee("Priya");
        Employee e3 = new Employee("Karthik");

        // Display employee details
        e1.display();
        e2.display();
        e3.display();

        // Display total number of employees
        System.out.println("Total Employees: " + Employee.count);
    }
}