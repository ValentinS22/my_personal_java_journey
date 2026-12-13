public class Main {
    public static void main(String[] args) {
        Main.exEight();
    }

    public static void exOne() {
        // use for loop to print 1 - 10
        for(int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
    public static void exTwo() {
        // use for loop to print 10 - 1
        for(int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }
    public static void exThree() {
        // print odd numbers from 1 to 20
        for(int i = 1; i <= 20; i++) {
            if(i % 2 == 1) {
                System.out.println(i);
            }
        }
    }
    public static void exFive() {
        // Calculate the sum of the numbers from 1 to 100. Expected: 5050.
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println(sum);
    }

    public static void exSix() {
        // Print the multiplication table of a number from 1 to 10.

        System.out.println("|---|-1-|-2-|-3-|-4-|-5-|-6-|-7-|-8-|-9-|-10-|");
        for(int i = 1; i <= 10; i++) {
            String multiplicationSequenceResults = "|-" + i + "-|";
            for( int j = 1; j <= 10; j++) {
                multiplicationSequenceResults += ("|-" + (i*j) + "-|");
            }
            System.out.println(multiplicationSequenceResults);
        }
    }

    public static void exSeven() {
        // character traversal
        String word = "Java";
        for(int i = 0; i < word.length(); i++) {
            System.out.println(word.charAt(i));
        }
    }

    public static void exEight() {
        // count a character 'a' or 'A'
        int counter = 0;
        String text = "Java Foundation";
        for(int i = 0; i < text.length(); i++) {
            if(text.charAt(i) == 'a' || text.charAt(i) == 'A') {
                counter++;
            }
        }
        System.out.println(text + ", contains " + counter + " 'a' or 'A'.");
    }
}
