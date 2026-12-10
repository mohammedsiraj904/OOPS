import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    static void display(LinkedList<String> stops) {
        if (stops.isEmpty()) {
            System.out.println("No bus stops in the route.");
            return;
        }
        System.out.println("Bus Route: " + stops);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> stops = new LinkedList<>();
        int choice;

        do {
            System.out.println("\n1.Add at beginning");
            System.out.println("2.Add at end");
            System.out.println("3.Add at position");
            System.out.println("4.Remove by stop name");
            System.out.println("5.Remove by position");
            System.out.println("6.Search stop");
            System.out.println("7.Display route");
            System.out.println("0.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter stop name: ");
                    stops.addFirst(sc.nextLine());
                    System.out.println("Stop added at beginning.");
                    break;

                case 2:
                    System.out.print("Enter stop name: ");
                    stops.addLast(sc.nextLine());
                    System.out.println("Stop added at end.");
                    break;

                case 3:
                    System.out.print("Enter stop name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter position (1 to " + (stops.size() + 1) + "): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    if (pos >= 1 && pos <= stops.size() + 1) {
                        stops.add(pos - 1, name);
                        System.out.println("Stop added at position " + pos + ".");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    String removeName = sc.nextLine();
                    if (stops.remove(removeName))
                        System.out.println("Stop removed successfully.");
                    else
                        System.out.println("Stop not found.");
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    int removePos = sc.nextInt();
                    sc.nextLine();
                    if (removePos >= 1 && removePos <= stops.size()) {
                        String removed = stops.remove(removePos - 1);
                        System.out.println(removed + " removed successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop name to search: ");
                    String searchName = sc.nextLine();
                    int index = stops.indexOf(searchName);
                    if (index != -1)
                        System.out.println(searchName + " found at position " + (index + 1) + ".");
                    else
                        System.out.println("Stop not found.");
                    break;

                case 7:
                    display(stops);
                    break;

                case 0:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}
