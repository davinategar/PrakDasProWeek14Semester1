public class CalculateTotalPurchaseNo {

    static int calculateTotalPurchase(int... prices) {
        int total = 0;

        for (int i = 0; i < prices.length; i++) {
            total += prices[i];
        }

        return total;
    }

    public static void main(String[] args) {
        int total1 = calculateTotalPurchase(15000);
        System.out.println("Total with 1 argument: Rp" + total1);

        int total3 = calculateTotalPurchase(15000, 20000, 10000);
        System.out.println("Total with 3 arguments: Rp" + total3);

        int total5 = calculateTotalPurchase(15000, 20000, 10000, 12000, 18000);
        System.out.println("Total with 5 arguments: Rp" + total5);
    }
}