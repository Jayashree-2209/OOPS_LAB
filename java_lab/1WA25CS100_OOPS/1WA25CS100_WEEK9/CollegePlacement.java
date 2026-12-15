import java.util.*;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("CGPA: " + cgpa);
        System.out.println("-------------------");
    }
}

public class CollegePlacement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        int ch;
        String usn, name, branch;
        double cgpa;

        do {
            System.out.println("\n--- COLLEGE PLACEMENT SYSTEM ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by USN");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("Student already exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);

                    students.add(s);
                    map.put(usn, s);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records found!");
                    } else {
                        for (Student st : students) {
                            st.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to search: ");
                    usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("Student Found!");
                        map.get(usn).display();
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (ch != 4);

        sc.close();
    }
}


