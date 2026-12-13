import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Main.exSeven();
    }

    public static void exOne() {
        // Read the users full name and greet the user

        Scanner scanner = new Scanner(System.in);
        System.out.print("Hi there, please enter your name: ");
        String inputName = scanner.nextLine().strip();

        System.out.println("Welcome, " + inputName);
    }

    public static void exTwo() {
        // read the users age and output the age of the user in the next year

        Scanner scanner = new Scanner(System.in);
        System.out.print("Hi there, please enter your age: ");
        int inputAge = Integer.parseInt(scanner.nextLine().strip());

        System.out.println("Newt year you will be " + (++inputAge));
    }

    public static void exThree() {
        // Read input for name, age and course pricing

        Scanner scanner = new Scanner(System.in);
        System.out.print("Hi there, please enter your Name: ");
        String name = scanner.nextLine().strip();
        System.out.print("We also need your age: ");
        int age = Integer.parseInt(scanner.nextLine().strip());
        System.out.print("And also the Price you paid for the course in $: ");
        double price = Double.parseDouble(scanner.nextLine().strip());

        System.out.println("Name: " + name + ", Age: " + age + ", course price: " + price + "$");
    }

    public static void exFour() {
        // turn input JAVA into java
        String input = "JAVA";
        System.out.println(input.strip().toLowerCase());

    }

    public static void exFive() {
        // accect yes, YES, y and Y as positive boolean values

        Scanner scanner = new Scanner(System.in);
        System.out.print("Do you want to continue? Ender yes or no: ");
        String rawInput = scanner.nextLine().strip();

        if(rawInput.equalsIgnoreCase("YES") || rawInput.equalsIgnoreCase("Y")) {
            System.out.println("Let's continue...");
        } else {
            System.out.println("Stopping now.");
        }
    }

    public static void exSix() {
        // Read and Calculate subtotal = unit price × quantity, then print the product information and subtotal.

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the product name: ");
        String productName = scanner.nextLine().strip();
        System.out.print("Enter the unit price in €: ");
        double unitPrice = Double.parseDouble(scanner.nextLine().strip());
        System.out.print("Enter the required quantity: ");
        double quantity = Integer.parseInt(scanner.nextLine().strip());

        System.out.println("Your subtotal is " + ((double)unitPrice * (double)quantity) + "€\n" +
                "Product name: " + productName + ", Unit price: " + unitPrice + ", Quantity: " + quantity);
    }

    public static void exSeven() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the students name: ");
        String studentName = scanner.nextLine().strip();
        System.out.print("Enter the mathematics mark: ");
        double mathMark = Double.parseDouble(scanner.nextLine().strip());
        System.out.print("Enter the english mark: ");
        double engMark = Double.parseDouble(scanner.nextLine().strip());
        System.out.print("Enter the science mark: ");
        double sciMark = Double.parseDouble(scanner.nextLine().strip());

        double totalAverage = (mathMark + engMark + sciMark) / 3.0D;
        int decimalAverage = (int) ((mathMark + engMark + sciMark) / 3);

        System.out.println("Total average: " + totalAverage + ", decimal Average: " + decimalAverage);
    }
}
