import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Main.exTen();
    }

    public static void exOne() {
        // Run a loop from 1 to 10. Stop the loop when 5 is reached.
        for(int i = 1; i <= 10; i++) {
            if(i == 5) {
                break;
            }
            System.out.println(i);
        }
    }

    public static void exTwo() {
        // Stop the loop after printing 5
        int i = 1;
        while(true) {
            System.out.println(i);
            if(i == 5) {
                break;
            }
            i++;
        }
    }

    public static void exThree() {
        // Print from 1 to 10, but do not print 5.
        for(int i = 1; i <= 10; i++) {
            if(i == 5) {
                continue;
            }
            System.out.println(i);
        }
    }

    public static void exFive() {
        String text = "Java Foundation";
        // Find the index of the first 'a' character and stop the loop as soon as a match is found.

        int foundIndex = 0;
        for(int i=0; i < text.length(); i++) {
            if(text.charAt(i) == 'a') {
                foundIndex = i;
                break;
            }
        }

        System.out.println("Index for first a: " + foundIndex);
    }

    static final int SENTINEL = -1;

    public static void exSix(){
        // The user enters numbers. When -1 is entered, stop the loop. Do not add the sentinel to the total.
        Scanner scanner = new Scanner(System.in);
        int inputNumber = 0;
        int total = 0;

        while(true) {
            System.out.print("Enter a number to add to the total or -1 to end: ");
            inputNumber = Integer.parseInt(scanner.nextLine().strip());
            if(inputNumber != SENTINEL) {
                total += inputNumber;
            } else {
                break;
            }
        }

        System.out.println("Total: " + total);
    }

    public static void exEight() {
        // Create a 3 × 3 nested loop. For each row, stop the inner loop when column 2 is reached. Expected:
        for(int i=1; i <= 3; i++) {
            for(int j=1; j <= 3; j++) {
                if(j == 2) {
                    break;
                } else {
                    System.out.println(i + ", " + j);
                }
            }
        }
    }

    public static void exNine() {
        // Inside a nested loop, exit both loops when the coordinate 2, 3 is found.
        outer:
        for(int i=1; i <= 3; i++) {
            for(int j=1; j <= 3; j++) {
                if(i == 2 && j == 3) {
                    break outer;
                } else {
                    System.out.println(i + ", " + j);
                }
            }
        }
    }

    public static void exTen() {
        // Iterate through the numbers from 1 to 20. Skip numbers that are not divisible by 3, and print only the divisible numbers.
        for(int i=1; i <=20; i++) {
            if(i % 3 != 0) {
                continue;
            } else {
                System.out.println("Number " + i + " is divisible by 3.");
            }
        }
    }
}
