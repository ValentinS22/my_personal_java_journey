package peThree;

// create these two overloads:
/*
static void printMessage(String message)
static void printMessage(String message, int times)
 */

public class peThree {
    static void printMessage(String message) {
        System.out.println(message);
    }
    static void printMessage(String message, int times) {
        for(int i=0; i<times; i++) {
            printMessage(message);
        }
    }
}
