/*creating  the java program that perform basic arithmatic oprations on two user input and 
handle invalid output and divide by zero using exception handling */

import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {

        double n1, n2;
        Scanner sc = new Scanner(System.in);

        System.out.println("===== CALCULATOR =====");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");

        System.out.print("Enter your choice (1-4): ");
        int op = sc.nextInt();

        System.out.print("Enter the first number: ");
        n1 = sc.nextDouble();

        System.out.print("Enter the second number: ");
        n2 = sc.nextDouble();

        switch (op) {
            case 1:
                System.out.println("Result: " + (n1 + n2));
                break;

            case 2:
                System.out.println("Result: " + (n1 - n2));
                break;

            case 3:
                System.out.println("Result: " + (n1 * n2));
                break;

            case 4:
                try {
                    if (n2 == 0) {
                        throw new ArithmeticException(
                            "Can't Divide By Zero!"
                        );
                    }
                    double div = n1 / n2;
                    System.out.println("Result: " + div);

                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                }
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
