import java.util.Scanner;

public class calculateTotalPrice07 {

    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("==== CAFE RESTAURANT MENU ====");
        System.out.println("1. Ice Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Chocolate - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static int calculateTotalPrice07(int menuChoice, int itemCount) {
        int[] itemPrice = {15000, 20000, 22000, 12000, 10000, 18000};

        return itemPrice[menuChoice - 1] * itemCount;
    }

    public static int calculateDiscount(int total, String promoCode, boolean isMember) {
        int promoDiscount = 0;
        int memberDiscount = 0;

        if (promoCode.equals("DISCOUNT50")) {
            promoDiscount = total * 50 / 100;
        } else if (promoCode.equals("DISCOUNT30")) {
            promoDiscount = total * 30 / 100;
        } else {
            System.out.println("Invalid promo code");
        }

        if (isMember) {
            memberDiscount = total * 10 / 100;
        }

        return promoDiscount + memberDiscount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String customerName = "Andi";
        boolean isMember = true;

        Menu(customerName, isMember);

        int grandTotal = 0;

        while (true) {
            System.out.print("\nEnter menu number (1-6, -1 to finish): ");
            int menuChoice = sc.nextInt();

            if (menuChoice == -1) {
                break;
            }

            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
                continue;
            }

            System.out.print("Enter the number of items: ");
            int itemCount = sc.nextInt();

            if (itemCount <= 0) {
                System.out.println("Invalid item count");
                continue;
            }

            int totalPrice = calculateTotalPrice07(menuChoice, itemCount);
            grandTotal += totalPrice;

            System.out.println("Subtotal for this item: Rp" + totalPrice);
        }

        System.out.print("\nEnter promo code: ");
        sc.nextLine();
        String promoCode = sc.nextLine();

        int discount = calculateDiscount(grandTotal, promoCode, isMember);
        int totalPayment = grandTotal - discount;

        System.out.println("\n==== PAYMENT DETAILS ====");
        System.out.println("Total price: Rp" + grandTotal);
        System.out.println("Discount amount: Rp" + discount);
        System.out.println("Total to be paid: Rp" + totalPayment);

        sc.close();
    }
}