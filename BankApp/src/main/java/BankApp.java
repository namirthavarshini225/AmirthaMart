import java.math.BigDecimal;
import java.util.Optional;
import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AccountService service = new AccountService();

        int choice;

        do {

            System.out.println("\n===== BANK APPLICATION =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("ID : ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Name : ");
                    String name = sc.nextLine();

                    System.out.print("PIN : ");
                    String pin = sc.next();

                    System.out.print("Type (SAVINGS/CURRENT) : ");
                    AccountType type =
                            AccountType.valueOf(
                                    sc.next().toUpperCase()
                            );

                    if (service.createAccount(
                            id, name, pin, type)) {

                        System.out.println(
                                "Account Created Successfully"
                        );
                    } else {

                        System.out.println(
                                "Account Creation Failed"
                        );
                    }

                    break;

                case 2:

                    System.out.print("ID : ");
                    id = sc.nextInt();

                    System.out.print("Amount : ");
                    BigDecimal deposit =
                            sc.nextBigDecimal();

                    if (service.deposit(id, deposit)) {

                        System.out.println(
                                "Deposit Successful"
                        );
                    } else {

                        System.out.println(
                                "Deposit Failed"
                        );
                    }

                    break;

                case 3:

                    System.out.print("ID : ");
                    id = sc.nextInt();

                    System.out.print("Amount : ");
                    BigDecimal withdraw =
                            sc.nextBigDecimal();

                    if (service.withdraw(id, withdraw)) {

                        System.out.println(
                                "Withdrawal Successful"
                        );
                    } else {

                        System.out.println(
                                "Withdrawal Failed"
                        );
                    }

                    break;

                case 4:

                    System.out.print("ID : ");
                    id = sc.nextInt();

                    Optional<BigDecimal> balance =
                            service.checkBalance(id);

                    if (balance.isPresent()) {

                        System.out.println(
                                "Balance : "
                                        + balance.get()
                        );
                    } else {

                        System.out.println(
                                "Account Not Found"
                        );
                    }

                    break;

                case 5:

                    System.out.println(
                            "Thank You"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid Choice"
                    );
            }

        } while (choice != 5);

        sc.close();
    }
}