public class Main {
    public static void main(String[] args) {
        System.out.println("Digit count of 4096: " + countDigits(4096));
        System.out.println("Digit count of 7: " + countDigits(7));
        System.out.println("Digit count of 256: " + countDigits(256));
        printUpTo(13);
        System.out.println(power(2,10) + " power 2, 10 should be 1024");
        System.out.println(power(3,4) + " power 3, 4 should be 81");
        System.out.println(power(5,0) + " power 5, 0 should be 1");
    }

    /*
        peOne
        Create static int countDigits(int number) without a loop.
        Assume number is 0 or positive.
        countDigits(4096) returns 4, and countDigits(7) and countDigits(0) both return 1.
        Hint: number / 10 drops the last digit.
     */
    static int countDigits(int number) {
        if(number < 10) {
           return 1;
        }
        return countDigits(number / 10) + 1;
    }

    /*
        peTwo
        Write a recursive method where printUpTo(5) prints:
        1
        2
        3
        4
        5
     */
    static void printUpTo(int number) {
        printUpTo(1, number);
    }

    static void printUpTo(int start, int limit) {
        System.out.println(start);
        if(start < limit) {
            printUpTo(start + 1, limit);
        } else {
            return;
        }
    }

    /*
        peThree
        Power
        Create static long power(int base, int exponent) using recursion, for an exponent of 0 or more.
        power(2, 10) returns 1024, power(3, 4) returns 81, and power(5, 0) returns 1.
     */
    static long power(int base, int exponent) {
        if(exponent == 0) {
            return 1;
        } else {
            return base * power(base, exponent - 1);
        }
    }

    
}
