import java.lang.reflect.Array;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        peOne();
        peTwo();
        peThree();
        peFour();
        peFive();
        peSeven();
        peEight();
        peNine();
        peTen();
    }

    static void peOne() {
        // print an array

        int[] numbers = {5, 10, 15};
        System.out.println(Arrays.toString(numbers));
    }

    static void peTwo() {
        // compare contents
        int[] first = {1, 2, 3};
        int[] second = {1, 2, 3};
        boolean equal = Arrays.equals(first, second);
        System.out.println(Arrays.toString(first) + "\n and\n" + Arrays.toString(second) + "\n are equal? " + equal);
    }

    static void peThree() {
        // copy an array
        String[] courses = {"Java", "Backend"};
        String[] coursesCopy = Arrays.copyOf(courses, courses.length);

        System.out.println("courses: " + Arrays.toString(courses) + "\ncopy of courses: " + Arrays.toString(coursesCopy));
    }

    static void peFour() {
        // larger copy with length 5
        int[] numbers = {10, 20, 30};
        int[] largerNumbersCopy = Arrays.copyOf(numbers, 5);
        System.out.println("numbers: " + Arrays.toString(numbers) + "\ncopy of numbers with length 5: " + Arrays.toString(largerNumbersCopy));
    }

    static void peFive() {
        // copy of a range --> create [20,30,40]
        int[] numbers = {10, 20, 30, 40, 50};
        int[] rangeCopyNumbers = Arrays.copyOfRange(numbers, 1,4);
        System.out.println(Arrays.toString(rangeCopyNumbers));
    }

    static void peSeven() {
        // Sort without changing the original
        int[] numbers = {3, 1, 2};
        int[] sortedNumbers = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sortedNumbers);

        System.out.println("original: " + Arrays.toString(numbers) + "\nsorted: " + Arrays.toString(sortedNumbers));
    }

    static void peEight() {
        // binary search --> check whether 30 exists
        int[] numbers = {10, 20, 30, 40};
        Arrays.sort(numbers);
        int searchIndex = Arrays.binarySearch(numbers, 30);
        if(searchIndex <= -1) {
            System.out.println("30 is not in: " + Arrays.toString(numbers));
        } else {
            System.out.println("30 is in: " + Arrays.toString(numbers));
        }
    }

    static void peNine() {
        // nested array printing
        int[][] values = {{1, 2}, {3, 4}};
        System.out.println(Arrays.deepToString(values));
    }

    static void peTen() {
        // nested equality
        int[][] first = {{1, 2}, {3, 4}};
        int[][] second = {{1, 2}, {5, 4}};

        System.out.println("It is " + Arrays.deepEquals(first, second) + " that\n" + Arrays.deepToString(first) + "\nand " + Arrays.deepToString(second) + "\nare equal.");
    }
}
