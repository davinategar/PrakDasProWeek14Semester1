# JOBSHEET 12: FUNCTIONS 1

Name: Davina Tegar Putri Ervia

NIM: 264107020083

GitHub: https://github.com/davinategar

# 1. Objectives

1. Students are able to understand how to use static functions in Java with parametersand return values.
2. Students are able to write programs using static functions and execute those functions.
3. Students are able to use varargs parameters and compare programs written with andwithout functions.

# 2. Practical Work

## 2.1 Experiment 1: Creating a Function Without Parameters

**The Code:**

```
public class cafe07 {
    public static void Menu() {
        
        System.out.println("==== CAFE RESTAURANT MENU ====");
        System.out.println("1. Ice Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static void main(String[] args) {
        Menu();
    }
}
```

**Result:**

![result-experiment1-1-jobsheet12](result-experiment1-1-jobsheet12.png)

**Question for Experiment 1:**

1. Does a function without parameters always have to be of type void? Explain, thengive one example of a parameterless function that returns a value in the context ofthe cafe program (for example, menuCount() which returns the value 6).

   **Answer:**
   No, A function without parameters does not always have to be void. It can use other return types, such as int, double, or String, as long as it returns a value.

   ```
   public static int menuCount() {
    return 6;
    }
   ```

   The menuCount() function has no parameters, but it returns the integer value 6. The int indicates that the function returns an integer, while return 6; sends the value back to the caller.

2. Call the Menu() function three times inside the main function, then run the program.Compare it with displaying the menu list three times by writing the statements directlyin main without a function: how many lines of code must be written in each approach?What are the benefits of using functions?

   **Answer:**
   The output will be repeat three times

   ![result-experiment1-2-jobsheet12](result-experiment1-2-jobsheet12.png)

3. Remove the static keyword from the Menu() function, then compile the program.What error message appears? Explain why this error occurs.

   **Answer:**
   This error occurs because the main() function is static, but the Menu() function is no longer static. A static method cannot directly call a non-static method without creating an object of the class first.

4. Move the declaration of the Menu() function below the main function, then run theprogram. Does the result change? Describe the execution flow of the program, fromthe moment it starts until the menu list appears on the screen, then explain why theorder in which functions are written inside a class does not affect their executionorder.

   **Answer:**
   No, the result does not change. The menu will still be displayed on the screen because Java allows methods to be declared in any order inside a class. The execution flow of the program is:

   1. The program starts executing from the main() function.
   2. Inside main(), the Menu() function is called.
   3. The program jumps to the Menu() function.
   4. The Menu() function executes all the System.out.println() statements in order.
   5. The menu list appears on the screen.
   6. After the Menu() function finishes, execution returns to main().
   7. The program ends.

## 2.2 Experiment 2: Creating a Function With Parameters

**The Code:**

```
public class CafePt207 {
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " +  customerName + "! ");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("==== CAFE RESTAURANT MENU ====");
        System.out.println("1. Ice Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static void main(String[] args) {
        Menu("Budi", false);
    }
}
```

**Run the program and observe the output.**

![result-experiment2-1-jobsheet12](result-experiment2-1-jobsheet12.png)

**Then change the call to Menu("Budi",false) and compare the results.**

![result-experiment2-2-jobsheet12](result-experiment2-2-jobsheet12.png)

**Questions for Experiment 2:**

1. What is the purpose of parameters in a function? Explain by referring to theparameters customerName and isMember of the Menu() function: how do the values passed from main affect the output? Compare the results of Menu("Andi",true) and Menu("Budi", false) in step 4.

   **Answer:**
   Parameters allow a function to receive data from the function call. In the Menu() function, customerName is used to display the customer's name, while isMember determines whether the customer receives the member discount message.

2. xplain the difference between a parameter and an argument by pointing directly atthe declaration Menu(String customerName, boolean isMember) and the callMenu("Andi", true).

   **Answer:**
   * A parameter is a variable declared in the function declaration, while an argument is the actual value passed when the function is called.
   * In Menu(String customerName, boolean isMember), customerName and isMember are parameters because they are declared in the function definition.
   * In Menu("Andi", true), "Andi" and true are arguments because they are the actual values passed to the function.

3. Try the following two calls one at a time: Menu() and Menu(true, "Andi"). Writedown the error message that appears for each call. Based on these two errors, whatrules must arguments follow when calling a function?

   **Answer:**

   * Menu(): This error occurs because Menu() requires two arguments, but no arguments are provided.
   * Menu(true, "Andi"): incompatible types: boolean cannot be converted to String, This error occurs because the arguments are passed in the wrong order. The first argument must be a String, and the second argument must be a boolean.

4. Modify the program as follows:

   a. Add a parameter visitHour (int) to the Menu() function. If visitHour is between14 and 16, display the message "Happy Hour! 20% discount on all drinks".

   **Answer:**

   ![result-experiment2-3-jobsheet12](result-experiment2-3-jobsheet12.png)

   b. Change the main function so that the customer name, member status (y/n), andvisit hour are read from the keyboard using Scanner, then passed as arguments toMenu().

   **Answer:**

   ```
   import java.util.Scanner;

   public class CafePt207 {

    public static void Menu(String customerName, boolean isMember, int visitHour) {
        System.out.println("Welcome, " + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        if (visitHour >= 14 && visitHour <= 16) {
            System.out.println("Happy Hour! 20% discount on all drinks");
        }

        System.out.println("==== CAFE RESTAURANT MENU ====");
        System.out.println("1. Ice Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customerName = input.nextLine();

        System.out.print("Are you a member? (y/n): ");
        char memberChoice = input.next().charAt(0);

        boolean isMember = (memberChoice == 'y' || memberChoice == 'Y');

        System.out.print("Enter visit hour (0-23): ");
        int visitHour = input.nextInt();

        Menu(customerName, isMember, visitHour);

        input.close();
      }
    }
   ```

   c. Test the program for a customer named "Budi" who is a member and arrives at 15:00.

   **Answer:**

   ![result-experiment2-3-jobsheet12](result-experiment2-3-jobsheet12.png)

5. Look at the following code snippet. Write down the output it produces, then explainwhy changing the value of name inside the changeName() function does not affect thevariable name in the main function. Based on this result, is a parameter the same as avariable in main? Explain.

   **Answer:**
   The output is Guest inside the function and Andi in the main function. This happens because Java uses pass-by-value, which means the value of the argument is copied into the parameter.
   When changeName(name) is called, the value "Andi" is copied into the parameter name. Inside the function, the parameter is changed to "Guest", but it does not change the original variable in main().
   Therefore, a parameter is not the same variable as the variable in main(). It is a separate local variable that receives a copy of the value.

## 2.3 Experiment 3: Creating a Function with a Return Value

**The Code:**

```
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

        int totalPrice = itemPrice[menuChoice - 1] * itemCount;
        return totalPrice;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Menu("Andi", true);

        System.out.print("\nEnter the menu number you want to order: ");
        int menuChoice = sc.nextInt();

        System.out.print("Enter the number of items you want to order: ");
        int itemCount = sc.nextInt();

        int totalPayment = calculateTotalPrice07(menuChoice, itemCount);

        System.out.println("Total price for your order: Rp" + totalPayment);

        sc.close();
    }
}
```

**The Result:**

![result-experiment3-1-jobsheet12](result-experiment3-1-jobsheet12.png)

**Questions for Experiment 3:**

1. State the return type and the parameters of the functioncalculateTotalPriceAttendanceNo, and explain what each parameter means in thecontext of the cafe program. Compare it with the Menu() function, which is of typevoid. When does a function need a return value, and when does it not?

   **Answer:**
   The return type of calculateTotalPrice07 is int, and it has two parameters: int menuChoice and int itemCount.

   * menuChoice represents the menu number selected by the customer.
   * itemCount represents the number of items ordered by the customer.
  
   The function calculates the total price by multiplying the item price by the number of items and returns the result using return totalPrice;.

2. Do the following two experiments, then compare the results:

   a. Call calculateTotalPriceAttendanceNo without storing its return value in thevariable totalPayment.

   **Answer:**
   No error occurs because Java allows the return value of a function to be ignored. However, the calculated total price is not stored in a variable or displayed, so the result cannot be used afterward in this code.

   b. Delete the line return totalPrice; and then compile.

   **Answer:**
   A compilation error occurs because the function has an int return type, which means it must return an integer value. Removing return totalPrice; makes the function unable to return the required value.

   Which one causes an error and which one does not? What can you conclude aboutthe rules for using return?

   **Answer:**
   A function with a non-void return type must return a value of the appropriate type. However, the returned value does not have to be stored when the function is called.

3. Run the program and enter menu number 7, then 0. What error appears and whatcauses it? Next, modify the program so that:

   a. the user can order more than one type of menu item (for example, menu items 1and 3 at once) and the program displays the grand total of the order;

   **Answer:**

   the code:

   ```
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
   ```

   The result:

   ![result-experiment3-2-jobsheet12](result-experiment3-2-jobsheet12.png)

   The program is modified by using a while loop to allow the user to order multiple menu items. Each item subtotal is calculated using the calculateTotalPrice07() function, then added to the grandTotal variable. The loop continues until the user enters -1.

   b. menu numbers outside the range 1 to 6 are rejected with the message "Menu notavailable".

   ![result-experiment3-3-jobsheet12](result-experiment3-3-jobsheet12.png)

4. Create a new function calculateDiscount(int total, String promoCode,boolean isMember) that returns the discount amount.

   a. If promoCode is "DISCOUNT50", the discount is 50%. If it is "DISCOUNT30", thediscount is 30%. Otherwise, display "Invalid promo code" and apply no promocode discount.

   **Answer:**

   ![result-experiment3-4-jobsheet12](result-experiment3-4-jobsheet12.png)

## Experiment 4: Varargs Functions

**The Code:**

```
public class CafeVisitorsAttendanceNo {

    static void listVisitors(String... visitorNames) {
        System.out.println("Visitor Name List:");

        for (int i = 0; i < visitorNames.length; i++) {
            System.out.println("- " + visitorNames[i]);
        }
    }

    public static void main(String[] args) {
        listVisitors("Ali", "Budi", "Citra");

        listVisitors("Andi");
        listVisitors("Doni", "Eti", "Fahmi", "Galih");

    }
}
```

**The Result:**

![result-experiment4-1-jobsheet12](result-experiment4-1-jobsheet12.png)

**Questions for Experiment 4:**

1. Explain what the notation of the parameter ```String... visitorNames``` inExperiment 4 means. How many arguments can be passed to this function? Prove itby calling listVisitors() without any arguments: does the program produce a compile-time error, a run-time error, or does it still run? What is the output?

   **Answer:**
   The notation String... visitorNames is called a varargs parameter. It allows a function to receive zero or more arguments of type String. We can pass 0, 1, 3, or even more visitor names without creating a different function.
   If we call listVisitors() without any arguments, the program does not produce a compile-time error or a run-time error. It still runs because varargs can accept zero arguments.

2. Inside the function, visitorNames is treated as an array. Prove this in the followingtwo ways:

   **Answer:**

   the code:

   ```
   public class CafeVisitors07 {

    static void listVisitors(String... visitorNames) {
        System.out.println("Visitor Name List:");

        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    public static void main(String[] args) {

        listVisitors("Ali", "Budi", "Citra");

        String[] guests = {"Ali", "Budi", "Citra"};
        listVisitors(guests);
    }
    }
   ```

   a. Modify the listVisitors function using a for-each loop.

   **Answer:**
   The function uses a for-each loop to access and display each visitor's name without using an index.

   b. Run the calls in the following code snippet:

   ```
   String[] guests = {"Ali", "Budi", "Citra"};
   listVisitors(guests);
   ```

   **Answer:**
   ![result-experiment4-2-jobsheet12](result-experiment4-2-jobsheet12.png)

   What can you conclude about the relationship between a varargs parameter and anarray?

   **Answer:**
   A varargs parameter is treated as an array in Java. We can pass multiple individual arguments or an existing array to the function.

3. Change the function to listVisitors(int tableNumber, String...visitorNames) so that it displays the table number along with the visitor list. Thentry changing its declaration to the following two forms, and compile:

   a. (String... visitorNames, int tableNumber)

   b. (String... visitorNames, int... tableNumber)

   Based on the results, state two rules for writing varargs parameters in Java.

   The code:

   ```
    public class CafeVisitorsAttendanceNo {

    static void listVisitors(int tableNumber, String... visitorNames) {
        System.out.println("Table Number: " + tableNumber);
        System.out.println("Visitor Name List:");

        for (int i = 0; i < visitorNames.length; i++) {
            System.out.println("- " + visitorNames[i]);
        }
    }

    public static void main(String[] args) {

        listVisitors(1, "Ali", "Budi", "Citra");
        listVisitors(2, "Andi");
        listVisitors(3, "Doni", "Eti", "Fahmi", "Galih");

    }
    }
  
    ```

  The result:

  ![result-experiment4-4-jobsheet12](result-experiment4-4-jobsheet12.png)

4. Create a function calculateTotalPurchase(int... prices) that returns thesum of all the prices passed to it. Test the function with 1, 3, and 5 arguments, thendisplay the results in the main function.

   **Answer:**

   Thwe Code:

   ```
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
   ```

   The Result:

   ![result-experiment4-3-jobsheet12](result-experiment4-3-jobsheet12.png)

## 2.5 Experiment 5: Writing Programs with Functions versus Without Functions

**The Code:**

```
import java.util.Scanner;

public class CuboidCalculator07 {

    static int calculateArea(int length, int width) {
        int area = length * width;
        return area;
    }

    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int length, width, height, area, volume;

        System.out.println("Enter the length");
        length = input.nextInt();

        System.out.println("Enter the width");
        width = input.nextInt();

        System.out.println("Enter the height");
        height = input.nextInt();

        area = calculateArea(length, width);
        System.out.println("The area of the rectangle is " + area);

        volume = calculateVolume(height, length, width);
        System.out.println("The volume of the cuboid is " + volume);

        input.close();
    }
}
```

**The Result:**

![result-experiment5-1-jobsheet12](result-experiment5-1-jobsheet12.png)

**Questions for Experiment 5:**

1. Run the program CuboidCalculatorAttendanceNo in both the version withoutfunctions and the version with functions, using the input length = 4, width = 3, andheight = 5. Is the output the same? Describe the execution order in the version withfunctions, from the moment the program starts until the area of the rectangle and thevolume of the cuboid are displayed, including when the calculateArea function iscalled from inside calculateVolume.

   **Answer:**

   ![result-experiment5-2-jobsheet12](result-experiment5-2-jobsheet12.png)

   Yes, both programs produce the same output because they use the same formulas to calculate the rectangle area and cuboid volume.

2. Look at the following program. Without running it, write down the output of theprogram, then run it to check your answer. Explain the order of function calls thatoccurs on lines 18 to 21.

   **Answer:**
   The output is 8 6 4 2 and 3 1. The execution starts from main(). On line 18, multiplyByTwo(3) returns 6, so a = 6. On line 19, multiplyByTwo(1) returns 2, then add(6, 2) returns 8, so b = 8.

3. The calculateVolume function is declared with the parameter order (int height,int a, int b) and called with calculateVolume(height, length, width).If the call is changed to calculateVolume(length, width, height), is theresult different? Why? Give one other example of a function whose result becomeswrong if the order of its arguments is swapped. Can the compiler detect such amistake? Compare it with the call Menu(true, "Andi") in Experiment 2.

   **Answer:**
   No, the result is not different. The calculateVolume function multiplies the height, length, and width. Since multiplication can be performed in any order, the result remains the same even if the arguments are swapped.

   Another example is a subtraction function such as calculateDifference(int a, int b), which returns a - b. If the arguments are swapped, the result will be different.

   The compiler cannot detect this mistake if both arguments have the same data type because the argument types still match the parameters. However, in Menu(true, "Andi") in Experiment 2, the compiler can detect the error because the argument types are in the wrong order: boolean and String do not match String and boolean.

4. Add the function calculateCuboidSurfaceArea(int length, int width,int height) that makes use of the calculateArea function. Then use the program tocalculate the surface area and volume of 3 cuboids of different sizes. Compare it withdoing the same thing in the version without functions: which version has more concisecode and is easier to fix if a formula is wrong? Explain why.

   **Answer:**

   ```
   import java.util.Scanner;

   public class CuboidCalculatorAttendanceNo {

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
   ```

   Result:

   ![result-experiment5-3-jobsheet12](result-experiment5-3-jobsheet12.png)   
    
   conclusion:
   The version with functions has more concise code and is easier to fix if a formula is wrong. The functions can be reused for different cuboids, so the formulas do not need to be written repeatedly. If a formula needs to be corrected, we only need to change it inside the function. In the version without functions, the formulas must be written separately, which makes the code longer and harder to maintain.

# Assignment

1. Create a solid geometry program according to your attendance number. In eachvariant, at least one function must call another function.

   a. Odd attendance numbers: create a class CylinderConeAttendanceNo with thefollowing functions:
   
   * circleArea(double r) which returns the area of a circle
   * cylinderVolume(double r, double h) which calls the circleAreafunction
   * cylinderSurfaceArea(double r, double h)Programming Fundamentals 20269
   * coneVolume(double r, double h) which calls the cylinderVolumefunction and then divides the result by 3
   
   b. Even attendance numbers: create a class CubePyramidAttendanceNo with thefollowing functions:
   
   * squareArea(int s) which returns the area of a square- cubeVolume(int s)
   * cubeSurfaceArea(int s) which calls the squareArea function
   * squarePyramidVolume(int s, int h) which calls the squareAreafunction and returns a value of type double (volume = base area × height ÷3).
   
   Make sure the division result is not truncated.

   c. The main function repeatedly displays a menu of calculation options, reads therequired input, calls the appropriate function, and stops when the user chooses0.

   **Answer:**

   the code:

   ```
   import java.util.Scanner;

    public class CuboidCalculatorAttendanceNo {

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
   ```

   Result:

   ![result-Assignment1-1-jobsheet12](result-Assignment1-1-jobsheet12.png)

2. A waste bank records the weight of waste deposits (kg) from N customers. Create aclass WasteBankAttendanceNo that contains the following functions:

   a. Function inputDeposits to:
   
   * Receive the parameter n (the number of customers)
   * Read the deposit weight of each customer from user input
   * Return an array containing the deposit data (return type double[])

   b. Function displayDeposits to:

    * Receive a parameter in the form of a deposit array
    * Display the deposit weight of each customer

   c. Function totalDeposits to:

   * Receive a parameter in the form of a deposit array
   * Calculate and return the total deposit weight of all customers (return typedouble)
  
   d. Function calculateBalance to:

   * Receive the parameters deposit weight (kg) and price per kg
   * Return the balance in rupiah (return type double). Use a price of Rp3,000 perkg and display the balance of each customer
  
   e. Function topDepositor to:

   * Receive a parameter in the form of a deposit array
   * Return the index of the customer with the largest deposit (return type int)
  
   f. Function main to:

   * Read the value of N (the number of customers) from user input
   * Call all of the functions above and display the results
  
   **Answer:**

   The code:

   ```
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
   ```

   The result:

   ![result-Assignment2-1-jobsheet12](result-Assignment2-1-jobsheet12.png)

3. Mr. Rudi runs a laundry business. Below is a summary of the laundry weight (kg) for 4types of services over 6 days:

   | Service     | Price/kg | Mon | Tue | Wed | Thu | Fri | Sat |
  |-------------|----------|-----|-----|-----|-----|-----|-----|
  | Wash & Dry  | Rp6,000  | 12  | 15  | 10  | 18  | 20  | 25  |
  | Wash & Iron | Rp8,000  | 20  | 18  | 22  | 15  | 30  | 35  |
  | Iron Only   | Rp5,000  | 8   | 5   | 10  | 7   | 6   | 12  |
  | Express     | Rp12,000 | 3   | 6   | 2   | 5   | 8   | 10  |

    a. Create a class LaundrySummaryAttendanceNo that is used to store and processthe data above using a 2-dimensional array, as well as 1-dimensional arrays forthe service names and the price per kg. Inside the class, create and use thefollowing functions:

   * A function to input the laundry weight data of every service for every day.
   * A function to display all of the data in table form.
   * The function totalPerService(int[][] data, int serviceIndex)that returns the total laundry weight of one service over 6 days.
   * A function to display the service with the highest total laundry weight (displaythe service name and its total).
   * The function busiestDay(int[][] data) that returns the index of theday with the largest total laundry weight.
   * A function to calculate and display the income of each service as well as thetotal income over 6 days.
  
   **Use the main function to call all of the functions above and display the results.**

   b. Modify the program in 3 (a) so that the number of services and the number ofdays are read from user input. For each service, the service name and the priceper kg are also read from user input, while the days are simply displayed as Day1, Day 2, and so on. Adjust the array sizes and the calculation process so that theprogram keeps working correctly.

   **Answer:**

   The code:

   ```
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
   ```

   The Result:

   ![result-Assignment3-1-jobsheet12](result-Assignment3-1-jobsheet12.png)
