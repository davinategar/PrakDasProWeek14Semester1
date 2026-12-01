import java.util.Scanner;

public class assignment3 {

    static Scanner input = new Scanner(System.in);

    static String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
    static int[] prices = {6000, 8000, 5000, 12000};
    static String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

    static int[][] inputData() {
        int[][] data = new int[services.length][days.length];

        for (int i = 0; i < services.length; i++) {
            System.out.println("\nEnter laundry weight for " + services[i]);

            for (int j = 0; j < days.length; j++) {
                System.out.print(days[j] + ": ");
                data[i][j] = input.nextInt();
            }
        }

        return data;
    }

    static void displayData(int[][] data) {
        System.out.println("\n=== LAUNDRY DATA ===");
        System.out.printf("%-15s", "Service");

        for (String day : days) {
            System.out.printf("%8s", day);
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s", services[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%8d", data[i][j]);
            }

            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;

        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }

        return total;
    }

    static void displayHighestService(int[][] data) {
        int highestIndex = 0;
        int highestTotal = totalPerService(data, 0);

        for (int i = 1; i < data.length; i++) {
            int total = totalPerService(data, i);

            if (total > highestTotal) {
                highestTotal = total;
                highestIndex = i;
            }
        }

        System.out.println("\nHighest laundry weight service: " + services[highestIndex]);
        System.out.println("Total weight: " + highestTotal + " kg");
    }

    static int busiestDay(int[][] data) {
        int busiestIndex = 0;
        int highestTotal = 0;

        for (int j = 0; j < data[0].length; j++) {
            int dailyTotal = 0;

            for (int i = 0; i < data.length; i++) {
                dailyTotal += data[i][j];
            }

            if (dailyTotal > highestTotal) {
                highestTotal = dailyTotal;
                busiestIndex = j;
            }
        }

        return busiestIndex;
    }

    static void displayIncome(int[][] data) {
        double totalIncome = 0;

        System.out.println("\n=== INCOME PER SERVICE ===");

        for (int i = 0; i < data.length; i++) {
            int totalWeight = totalPerService(data, i);
            double income = (double) totalWeight * prices[i];

            System.out.println(services[i] + ": Rp" + income);
            totalIncome += income;
        }

        System.out.println("Total income: Rp" + totalIncome);
    }

    public static void main(String[] args) {
        int[][] data = inputData();

        displayData(data);

        System.out.println("\n=== TOTAL PER SERVICE ===");

        for (int i = 0; i < data.length; i++) {
            System.out.println(services[i] + ": " + totalPerService(data, i) + " kg");
        }

        displayHighestService(data);

        int busiestIndex = busiestDay(data);
        System.out.println("\nBusiest day: " + days[busiestIndex]);

        displayIncome(data);

        input.close();
    }
}