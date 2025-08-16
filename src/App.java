import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        double initialBalance;
        Bank bank;


        while (true) {
            System.out.print("What is your initial balance?: ");
            try {
                initialBalance = sc.nextDouble();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number for the initial balance.");
                sc.nextLine();
                continue;
            } try {
                bank = new Bank(initialBalance);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        
        
        System.out.println("**************");
        System.out.println("Welcome to Sean's Bank!");
        System.out.printf("Your initial balance is: $%.2f%n", bank.getBalance());
        boolean running = true;

        while (running) {
            System.out.println(MENU);

            System.out.print("Enter your action: ");
            char action = Character.toUpperCase(sc.next().charAt(0));
            sc.nextLine();

            switch (action) {
                case 'D' -> {
                    System.out.println("**************");
                    double amount = readDouble(sc, "Enter deposit amount: ");

                    try {
                        bank.deposit(amount);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 'W' -> {
                    System.out.println("**************");
                    double amount = readDouble(sc, "Enter withdrawal amount: ");

                    try {
                        bank.withdraw(amount);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 'B' -> {
                    System.out.println("**************");
                    System.out.printf("Current balance: $%.2f%n", bank.getBalance());
                }
                case 'H' -> {
                    System.out.println("**************");
                    var history = bank.getTransactionHistory();
                    if (history.isEmpty()) {
                        System.out.println("No transactions recorded.");
                    } else {
                        System.out.println("TRANSACTION HISTORY:");
                        for (Transaction transaction : history) {
                            System.out.println(transaction);
                        }
                    }
                }
                case 'Q' -> {
                    running = false;
                }
                default -> {
                    System.out.println("**************");
                    System.out.println("Invalid action. Please enter D, W, B, H, or Q.");
                }
            }

            System.out.println("**************");
            System.out.println("Thank you for using Sean's Bank. Goodbye!");
            sc.close();
        }
    }

    private static double readDouble(Scanner sc, String prompt) {
        System.out.print(prompt);
        try {
            double value = sc.nextDouble();
            return value;
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number.");
            sc.nextLine();
            return 0.00;
        }
    }

    private static final String MENU = """
**************
BANKING SYSTEM
**************
(D)EPOSIT
(W)ITHDRAW
(B)ALANCE
(H)ISTORY
(Q)UIT
**************""";
}