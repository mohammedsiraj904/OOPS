import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    private String usn;
    private String name;
    private Integer marks;
    private Result resultStatus;

    Student(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks; // Autoboxing: int to Integer
        determineResult();
    }

    private void determineResult() {
        int value = marks; // Unboxing: Integer to int

        if (value == -1)
            resultStatus = Result.ABSENT;
        else if (value >= 40)
            resultStatus = Result.PASS;
        else
            resultStatus = Result.FAIL;
    }

    void display() {
        System.out.println("\nStudent Details");
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + resultStatus);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 for absent): ");
        int marks = sc.nextInt();

        if (marks < -1 || marks > 100) {
            System.out.println("Invalid marks. Enter -1 or a value from 0 to 100.");
            return;
        }

        Student s = new Student(usn, name, marks);
        s.display();
    }
}
