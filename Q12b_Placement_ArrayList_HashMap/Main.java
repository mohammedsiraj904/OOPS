import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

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
        System.out.println("USN: " + usn + ", Name: " + name
            + ", Branch: " + branch + ", CGPA: " + cgpa);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();
        int choice;

        do {
            System.out.println("\n1.Register Student");
            System.out.println("2.Search by USN");
            System.out.println("3.Remove by USN");
            System.out.println("4.Display All Students");
            System.out.println("0.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();
                    if (studentMap.containsKey(usn)) {
                        System.out.println("Student already registered.");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();
                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);
                    students.add(s);
                    studentMap.put(usn, s);
                    System.out.println("Student registered successfully.");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    String searchUSN = sc.nextLine();
                    Student found = studentMap.get(searchUSN);
                    if (found != null)
                        found.display();
                    else
                        System.out.println("Student not found.");
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    String removeUSN = sc.nextLine();
                    Student removed = studentMap.remove(removeUSN);
                    if (removed != null) {
                        students.remove(removed);
                        System.out.println("Student removed successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No students registered.");
                    } else {
                        System.out.println("Registered Students:");
                        Iterator<Student> it = students.iterator();
                        while (it.hasNext())
                            it.next().display();
                    }
                    break;

                case 0:
                    System.out.println("Exiting Placement Registration System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}
