class Student {
    // Instance variables
    String name;
    int rollNo;

    // Method to display student details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }

    public static void main(String[] args) {
        // Creating first student object
        Student s1 = new Student();
        s1.name = "Rahul";
        s1.rollNo = 101;

        // Creating second student object
        Student s2 = new Student();
        s2.name = "Priya";
        s2.rollNo = 102;

        // Displaying details
        s1.display();
        System.out.println();

        s2.display();
    }
}