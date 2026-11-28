import transaction.Account;
import reports.Report;

public class Main {
    public static void main(String[] args) {
        Account account = new Account(1001, 5000.00);
        account.deposit(2000.00);
        account.withdraw(1500.00);

        Report report = new Report();
        report.generate(account);
    }
}
