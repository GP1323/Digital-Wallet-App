import java.util.*;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}

class Wallet {
    private String owner;
    private double balance;

    Wallet(String owner) {
        this.owner = owner;
        this.balance = 0.0;
    }

    void addMoney(double amount) {
        balance += amount;
        System.out.println("₹" + amount + " added successfully!");
    }

    void spendMoney(double amount) throws InsufficientFundsException {
        if (amount > balance)
            throw new InsufficientFundsException("Not enough balance!");
        balance -= amount;
        System.out.println("₹" + amount + " spent successfully!");
    }

    void viewBalance() {
        System.out.printf("%s's Wallet Balance: ₹%.2f%n", owner, balance);
    }
}

public class DigitalWalletApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter wallet owner name: ");
        Wallet w = new Wallet(sc.nextLine());

        while (true) {
            System.out.println("\n1. Add Money\n2. Spend Money\n3. Check Balance\n4. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter amount to add: ");
                        w.addMoney(sc.nextDouble());
                    }
                    case 2 -> {
                        System.out.print("Enter amount to spend: ");
                        w.spendMoney(sc.nextDouble());
                    }
                    case 3 -> w.viewBalance();
                    case 4 -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (InsufficientFundsException e) {
                System.out.println("⚠️ " + e.getMessage());
            }
        }
    }
}
