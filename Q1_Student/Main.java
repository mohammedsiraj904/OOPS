import java.util.Scanner;

class Student {
    private String usn;
    private String name;

    void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine());
        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            students[i] = new Student();
            System.out.println("\nEnter details of Student " + (i + 1));
            students[i].accept(sc);
        }

        System.out.println("\nStudent Details:");
        for (Student student : students) {
            student.display();
            System.out.println();
        }
        sc.close();
    }
}
