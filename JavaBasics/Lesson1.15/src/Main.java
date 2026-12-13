import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Main.exOne();
    }

    public static void exOne() {
        // Take an integer and print Even or Odd;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer to know if it is even or odd: ");
        int inputNumber = Integer.parseInt(scanner.nextLine().strip());
        if (inputNumber % 2 == 1) {
            System.out.println("Odd");
        } else {
            System.out.println("Even");
        }
    }

    public static void exTwo() {
        // For an integer, determine whether it is Positive, Negative or Zero.

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer to know if it is positive or negative or zero: ");
        int inputNumber = Integer.parseInt(scanner.nextLine().strip());
        if (inputNumber > 0) {
            System.out.println("Positive");
        } else if(inputNumber < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
    }
}
