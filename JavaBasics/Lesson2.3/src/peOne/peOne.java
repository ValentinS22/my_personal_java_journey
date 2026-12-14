package peOne;

public class peOne {
}
 // Identify the problem
/*
static void example() {
    if (true) {
        String message = "Hello";
    }
    System.out.println(message);
}
*/
// Solution:
/*
static void example() {
    if (true) { // if is unnecessary because it is always true
        String message = "Hello"; // message is defined in the if-block
    }
    System.out.println(message); // message can not be accesed here
}
 */