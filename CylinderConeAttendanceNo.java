import java.util.Scanner;

public class CylinderConeAttendanceNo {

    static double circleArea(double r) {
        return Math.PI * r * r;
    }

    static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }

    static double cylinderSurfaceArea(double r, double h) {
        return 2 * Math.PI * r * (r + h);
    }

    static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== SOLID GEOMETRY CALCULATOR ===");
            System.out.println("1. Circle Area");
            System.out.println("2. Cylinder Volume");
            System.out.println("3. Cylinder Surface Area");
            System.out.println("4. Cone Volume");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter radius: ");
                    double r1 = input.nextDouble();
                    System.out.println("Circle area: " + circleArea(r1));
                    break;

                case 2:
                    System.out.print("Enter radius: ");
                    double r2 = input.nextDouble();
                    System.out.print("Enter height: ");
                    double h2 = input.nextDouble();
                    System.out.println("Cylinder volume: " + cylinderVolume(r2, h2));
                    break;

                case 3:
                    System.out.print("Enter radius: ");
                    double r3 = input.nextDouble();
                    System.out.print("Enter height: ");
                    double h3 = input.nextDouble();
                    System.out.println("Cylinder surface area: " + cylinderSurfaceArea(r3, h3));
                    break;

                case 4:
                    System.out.print("Enter radius: ");
                    double r4 = input.nextDouble();
                    System.out.print("Enter height: ");
                    double h4 = input.nextDouble();
                    System.out.println("Cone volume: " + coneVolume(r4, h4));
                    break;

                case 0:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 0);

        input.close();
    }
}