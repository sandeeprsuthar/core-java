package unit02;

import java.util.Scanner;

/**
 * P17 - Real world: ATM console menu.
 * Uses a do-while menu loop, switch, methods, static fields, input validation and a PIN check
 * with limited attempts.
 *
 * Sample input: 1111 | 4321 | 1 | 2 | 5000 | 3 | 25000 | 3 | 1500 | 4 | 5
 *
 * @author sandeeprsuthar
 */
public class P17_ATMMenu {

    static final int PIN = 4321, MAX_ATTEMPTS = 3;
    static final double DAILY_LIMIT = 20000;
    static double balance = 12500;
    static double withdrawnToday = 0;
    static final StringBuilder miniStatement = new StringBuilder();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== Welcome to DDU Bank ATM =====");

        if (!login(sc)) {
            System.out.println("Card blocked after " + MAX_ATTEMPTS + " wrong PINs. Please contact your branch.");
            return;
        }

        int choice;
        do {
            System.out.println("\n1. Balance  2. Deposit  3. Withdraw  4. Mini statement  5. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1: System.out.printf("Available balance: Rs. %.2f%n", balance); break;
                case 2: deposit(readAmount(sc)); break;
                case 3: withdraw(readAmount(sc)); break;
                case 4: System.out.println("Mini statement:\n" + (miniStatement.length() == 0 ? "  (no transactions)" : miniStatement)); break;
                case 5: System.out.println("Thank you. Please take your card."); break;
                default: System.out.println("Invalid choice");
            }
        } while (choice != 5);
    }

    static boolean login(Scanner sc) {
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("Enter PIN: ");
            if (sc.nextInt() == PIN) { System.out.println("PIN accepted."); return true; }
            System.out.println("Wrong PIN. " + (MAX_ATTEMPTS - attempt) + " attempt(s) left.");
        }
        return false;
    }

    static double readAmount(Scanner sc) {
        System.out.print("Amount: ");
        return sc.nextDouble();
    }

    static void deposit(double amount) {
        if (amount <= 0) { System.out.println("Amount must be positive"); return; }
        balance += amount;
        miniStatement.append(String.format("  CR %10.2f   bal %10.2f%n", amount, balance));
        System.out.printf("Deposited Rs. %.2f%n", amount);
    }

    static void withdraw(double amount) {
        if (amount <= 0 || amount % 100 != 0) System.out.println("Enter a multiple of Rs. 100");
        else if (amount > balance) System.out.println("Insufficient balance");
        else if (withdrawnToday + amount > DAILY_LIMIT) System.out.printf("Daily limit exceeded. You can withdraw Rs. %.0f more today%n", DAILY_LIMIT - withdrawnToday);
        else {
            balance -= amount;
            withdrawnToday += amount;
            miniStatement.append(String.format("  DR %10.2f   bal %10.2f%n", amount, balance));
            System.out.printf("Please collect Rs. %.0f%n", amount);
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P17_ATMMenu
Input  : 1111  /  4321  /  1  /  2  /  5000  /  3  /  25000  /  3  /  1500  /  4  /  5   (typed values are shown after each prompt)
--------------------------------------------------------------------------------
===== Welcome to DDU Bank ATM =====
Enter PIN: 1111
Wrong PIN. 2 attempt(s) left.
Enter PIN: 4321
PIN accepted.

1. Balance  2. Deposit  3. Withdraw  4. Mini statement  5. Exit
Choose: 1
Available balance: Rs. 12500.00

1. Balance  2. Deposit  3. Withdraw  4. Mini statement  5. Exit
Choose: 2
Amount: 5000
Deposited Rs. 5000.00

1. Balance  2. Deposit  3. Withdraw  4. Mini statement  5. Exit
Choose: 3
Amount: 25000
Insufficient balance

1. Balance  2. Deposit  3. Withdraw  4. Mini statement  5. Exit
Choose: 3
Amount: 1500
Please collect Rs. 1500

1. Balance  2. Deposit  3. Withdraw  4. Mini statement  5. Exit
Choose: 4
Mini statement:
  CR    5000.00   bal   17500.00
  DR    1500.00   bal   16000.00


1. Balance  2. Deposit  3. Withdraw  4. Mini statement  5. Exit
Choose: 5
Thank you. Please take your card.
*/
