public class Main {
    public static void main(String[] args) {

    }

    public static void exTwo() {
        /*
        int firstNumber = 20;
        int secondNumber = 6;
        Calculate:
        
        Addition
        Subtraction
        Multiplication
        Integer division
        Remainder
        * */

        int firstNumber = 20;
        int secondNumber = 6;
        
        System.out.println("Addition: " + (firstNumber + secondNumber));
        System.out.println("Subtraction: " + (firstNumber - secondNumber));
        System.out.println("Multiplication: " + (firstNumber * secondNumber));
        System.out.println("Integer division: " + (firstNumber / secondNumber));
        System.out.println("Remainder: " + (firstNumber % secondNumber));
    }

    public static void exThree() {
        /*
        * rewrite in short form
        * score = score + 10;
        * balance = balance - 500;
        * price = price * 2;
        * */

        int score = 10;
        score += 10;

        int balance = 1000;
        balance -= 500;

        int price = 42;
        price *= 2;
    }

    public static void exFour() {
        /*
        * Predict
            int firstValue = 10;
            int secondValue = 20;
            firstValue == secondValue --> false
            firstValue != secondValue --> true
            firstValue < secondValue --> true
            firstValue >= 10 --> true
        * */
    }

    public static void exFive() {
        // A mark is valid if it is between 0 and 100. Write the Java boolean expression.
        int mark = 50;
        boolean markIsValid = (mark >= 0) && (mark <= 100);
    }

    public static void exSix() {
        // Login is allowed only if both are valid.
        boolean emailValid = true;
        boolean passwordValid = false;

        boolean canLogin = emailValid && passwordValid;
    }

    public static void exSeven() {
        // Enrollment requirements
        // Age at least 18
        // Email verified
        // Account is not blocked
        // Enrollment is open

        int age = 21;
        boolean emailVerified = false;
        boolean accountBlocked = true;
        boolean enrollmentOpen = true;

        boolean canEnroll = age >= 18 && emailVerified && !accountBlocked && enrollmentOpen;
    }
}
