import java.util.Scanner;

public class aassignment1 {

    // Function to calculate rectangle area
    static int calculateArea(int length, int width) {
        return length * width;
    }

    // Function to calculate cuboid volume
    static int calculateVolume(int height, int length, int width) {
        return calculateArea(length, width) * height;
    }

    // Function to calculate cuboid surface area
    static int calculateCuboidSurfaceArea(int length, int width, int height) {
        int surfaceArea = 2 * (
            calculateArea(length, width) +
            calculateArea(length, height) +
            calculateArea(width, height)
        );

        return surfaceArea;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n=== Cuboid " + i + " ===");

            System.out.print("Enter the length: ");
            int length = input.nextInt();

            System.out.print("Enter the width: ");
            int width = input.nextInt();

            System.out.print("Enter the height: ");
            int height = input.nextInt();

            int volume = calculateVolume(height, length, width);
            int surfaceArea = calculateCuboidSurfaceArea(length, width, height);

            System.out.println("The volume of the cuboid is " + volume);
            System.out.println("The surface area of the cuboid is " + surfaceArea);
        }

        input.close();
    }
}