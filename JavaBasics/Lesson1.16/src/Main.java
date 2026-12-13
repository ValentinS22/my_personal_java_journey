public class Main {

    public static void main(String[] args) {
    }

    public static void exOne(int weekday) {
        // using numbers for days
        switch (weekday) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Invalid input");
        }
    }

    public static void exTwo(int weekday) {
        // Weekday or Weekend
        switch (weekday) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
            case 6, 7 -> System.out.println("Weekend");
            default -> System.out.println("Invalid input");
        }
    }

    public static void exFour(char grade) {
        // print grade description
        switch (grade) {
            case 'A' -> System.out.println("Excellent");
            case 'B' -> System.out.println("Very good");
            case 'C' -> System.out.println("Good");
            case 'D' -> System.out.println("Needs improvement");
            case 'F' -> System.out.println("Failed");
            default -> System.out.println("Only the grades 'A', 'B', 'C', 'D' and 'F' are allowed!");
        }
    }

    public static void exSeven(int test) {
        //Write a switch expression where one case: 1.Prints a message 2.yields a String value from the block
        System.out.println("yielded value: " +
            switch(test) {
                case 1 -> {
                    System.out.println("Hello there!");
                    yield("Bonjour!");
                }
                default -> {
                    System.out.println("Nothing to do here");
                    yield("");
                }
            }
        );
    }
}
