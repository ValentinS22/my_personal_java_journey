import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        peSix();
    }

    public static void peOne() {
        // Create an int[] using the values 10, 20, 30, 40, and 50. Then print the third element.
        int[] someArray = {10,20,30,40,50};
        System.out.println(someArray[4]);
    }

    public static void peTwo() {
        String[] courses = {"Java", "Python", "Go"};
        // replace Python with Backend Development
        int pythonIndex = -1;
        for(int i=0; i< courses.length; i++) {
            if(courses[i] == "Python") {
                pythonIndex = i;
                break;
            }
        }
        if(pythonIndex != -1) {
            courses[pythonIndex] = "Backend Development";
        }
    }

    public static void peThree() {
        int[] numbers = {5, 10, 15, 20};
        // Print first and last element;
        System.out.println(numbers[0]);
        System.out.println(numbers[numbers.length -1]);
    }

    public static void peSix() {
        // Fix the index bug
        /*
            int[] numbers = new int[5];
            for (int index = 0; index <= numbers.length; index++) {
                System.out.println(numbers[index]);
            }
         */
        int[] numbers = new int[5];
        for (int index = 0; index < numbers.length; index++) {
            System.out.println(numbers[index]);
        }
    }
}
