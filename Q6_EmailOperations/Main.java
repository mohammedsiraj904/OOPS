import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine().trim();
        System.out.println("Length: " + email.length());

        int at = email.indexOf('@');
        if (at <= 0 || at != email.lastIndexOf('@') || at == email.length() - 1) {
            System.out.println("Invalid email format: expected username@domain");
            sc.close();
            return;
        }

        String username = email.substring(0, at);
        String domain = email.substring(at + 1);
        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);

        if (domain.equalsIgnoreCase("bmsce.ac.in"))
            System.out.println("Institution check: Valid BMSCE domain");
        else
            System.out.println("Institution check: Not a BMSCE domain");

        String lower = email.toLowerCase();
        System.out.println("Lowercase email: " + lower);

        System.out.print("Enter prefix to check: ");
        String prefix = sc.nextLine();
        System.out.println("Starts with prefix: " + email.startsWith(prefix));
        System.out.println("Ends with bmsce.ac.in: " + lower.endsWith("bmsce.ac.in"));

        String updated = lower.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated email: " + updated);

        System.out.print("Enter sequence to search: ");
        String sequence = sc.nextLine();
        System.out.println("Contains sequence: " + lower.contains(sequence.toLowerCase()));
        System.out.println("Trimmed email: " + email.trim());

        System.out.print("Enter another email to compare: ");
        String email2 = sc.nextLine().trim();
        System.out.println("Emails identical (ignoring case): " + email.equalsIgnoreCase(email2));
        sc.close();
    }
}
