public class Main {

    public static void main(String[] args) {
        Main.exFive();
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
}
