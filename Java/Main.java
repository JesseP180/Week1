import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Simple Calculator");

        while (true) {
            System.out.println();
            System.out.println("Choose an operation:");
            System.out.println("1) Add");
            System.out.println("2) Subtract");
            System.out.println("3) Multiply");
            System.out.println("4) Divide");
            System.out.println("5) Modulo");
            System.out.println("6) Power");
            System.out.println("0) Exit");
            System.out.print("Choice: ");

            int choice;
            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }
            choice = sc.nextInt();

            if (choice == 0) {
                break;
            }

            System.out.print("Enter first number: ");
            double a = readDouble(sc);

            System.out.print("Enter second number: ");
            double b = readDouble(sc);

            switch (choice) {
                case 1:
                    System.out.println("Result: " + (a + b));
                    break;
                case 2:
                    System.out.println("Result: " + (a - b));
                    break;
                case 3:
                    System.out.println("Result: " + (a * b));
                    break;
                case 4:
                    if (b == 0) {
                        System.out.println("Error: Division by zero.");
                    } else {
                        System.out.println("Result: " + (a / b));
                    }
                    break;
                case 5:
                    if (b == 0) {
                        System.out.println("Error: Division by zero.");
                    } else {
                        System.out.println("Result: " + (a % b));
                    }
                    break;
                case 6:
                    System.out.println("Result: " + Math.pow(a, b));
                    break;
                default:
                    System.out.println("Unknown choice.");
            }
        }

        sc.close();
        System.out.println("Goodbye!");
    }

    private static double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            sc.next();
            System.out.print("Please enter a valid number: ");
        }
        return sc.nextDouble();
    }
}
