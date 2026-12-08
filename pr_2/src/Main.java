import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter boolean value b (true/false): ");
        while (!scanner.hasNextBoolean()) {
            System.out.print("Invalid input. Enter true or false: ");
            scanner.next();
        }
        boolean b = scanner.nextBoolean();

        System.out.print("Enter integer value i: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter an integer: ");
            scanner.next();
        }
        int i = scanner.nextInt();

        int result = 0;

        if (b) {
            if (i <= -6) {
                result = i - 10;
            } else {
                result = i + 1;
            }
        } else {
            if (i < 8) {
                result = i - 1;
            } else {
                result = i + 10;
            }
        }

        System.out.println("Result = " + result);

        scanner.close();
    }
}