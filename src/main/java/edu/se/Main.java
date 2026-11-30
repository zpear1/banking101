
package edu.se;

public class Main {
    public static void main(String[] args) {

        AccountService service = new AccountService();

        Account account = service.createAccount(
                "Checking", "Test Customer", 500.00
        );

        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Type: " + account.getType());
        System.out.println("Account Holder: " + account.getHolderName());
        System.out.println("Balance: $" + account.getBalance());
    }
}
