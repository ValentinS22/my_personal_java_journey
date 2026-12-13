import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Main.exEight();
    }

    public static void exOne() {
        // loop 1 to 10 with while
        int i = 1;
        while(i <=10) {
            System.out.println(i);
            i++;
        }
    }

    public static void exFive() {
        // Repeat the input until the user enters a valid age. The valid range is 0 to 150.

        int age = 0;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.print("Please enter your age (0 - 150): ");
            age = Integer.parseInt(scanner.nextLine().strip());
        } while(age < 0 || age > 150);
    }

    public static void exSeven(){
        Scanner scanner = new Scanner(System.in);
        String inputName = "";
        do {
            System.out.print("Please enter your name: ");
            inputName = scanner.nextLine().strip();
        } while(inputName.isBlank());
    }

    static final int SENTINEL = -1;

    public static void exEight() {
        Scanner scanner = new Scanner(System.in);
        int inputNumber = 0;
        int total = 0;

        do {
            System.out.print("Enter a number to add to the total or -1 to end: ");
            inputNumber = Integer.parseInt(scanner.nextLine().strip());
            if(inputNumber != SENTINEL) {
                total += inputNumber;
            }
        } while (inputNumber != SENTINEL);

        System.out.println("Total: " + total);
    }
}
