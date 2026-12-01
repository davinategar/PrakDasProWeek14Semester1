import java.util.Scanner;

public class assignment2 {

    static Scanner input = new Scanner(System.in);

    static double[] inputDeposits(int n) {
        double[] deposits = new double[n];

        for (int i = 0; i < deposits.length; i++) {
            System.out.print("Enter deposit weight for customer " + (i + 1) + " (kg): ");
            deposits[i] = input.nextDouble();
        }

        return deposits;
    }

    static void displayDeposits(double[] deposits) {
        System.out.println("\n=== DEPOSIT DATA ===");

        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Customer " + (i + 1) + ": " + deposits[i] + " kg");
        }
    }

    static double totalDeposits(double[] deposits) {
        double total = 0;

        for (int i = 0; i < deposits.length; i++) {
            total += deposits[i];
        }

        return total;
    }

    static double calculateBalance(double depositWeight, double pricePerKg) {
        return depositWeight * pricePerKg;
    }

    static int topDepositor(double[] deposits) {
        int topIndex = 0;

        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[topIndex]) {
                topIndex = i;
            }
        }

        return topIndex;
    }

    public static void main(String[] args) {
        System.out.print("Enter the number of customers: ");
        int n = input.nextInt();

        double[] deposits = inputDeposits(n);

        displayDeposits(deposits);

        double total = totalDeposits(deposits);
        System.out.println("\nTotal deposit weight: " + total + " kg");

        double pricePerKg = 3000;

        System.out.println("\n=== CUSTOMER BALANCES ===");
        for (int i = 0; i < deposits.length; i++) {
            double balance = calculateBalance(deposits[i], pricePerKg);
            System.out.println("Customer " + (i + 1) + ": Rp" + balance);
        }

        int topIndex = topDepositor(deposits);
        System.out.println("\nTop depositor: Customer " + (topIndex + 1));
        System.out.println("Deposit weight: " + deposits[topIndex] + " kg");

        input.close();
    }
}