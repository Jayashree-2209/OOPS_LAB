import java.util.Scanner;

class Student {
    // Instance variables
    private String usn;
    private String name;

    // Method to accept student details
    public void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        this.usn = sc.nextLine();
        
        System.out.print("Enter Name: ");
        this.name = sc.nextLine();
    }

    // Method to display student details
    public void display() {
        System.out.printf("%-15s %-25s%n", this.usn, this.name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume the leftover newline character

        // Create an array to hold multiple Student objects
        Student[] students = new Student[n];

        // Instantiate objects and accept details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            students[i] = new Student();
            students[i].accept(sc);
        }

        // Display details of all students
        System.out.println("\n--- Student Details ---");
        System.out.printf("%-15s %-25s%n", "USN", "Name");
        System.out.println("----------------------------------------");
        
        for (int i = 0; i < n; i++) {
            students[i].display();
        }

        sc.close();
    }
}
