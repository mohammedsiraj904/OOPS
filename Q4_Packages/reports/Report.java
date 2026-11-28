package reports;

import transaction.Account;

public class Report {
    public void generate(Account account) {
        System.out.println("\n----- TRANSACTION REPORT -----");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.printf("Current Balance: Rs. %.2f%n", account.getBalance());
        System.out.println("------------------------------");
    }
}
