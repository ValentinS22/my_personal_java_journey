public class Main {

    public static void main(String[] args) {
        Main.exNine();
    }

    public static void exOne() {
        String studentName, courseName, emailAdress, country, errorMessage;
    }

    public static void exTwo() {
        /*
            Empty, Blank or Null
            String firstValue = ""; --> Empty
            String secondValue = "   "; --> Blank
            String thirdValue = null; --> Null
            String fourthValue = "Java"; --> Neither empty, nor blank nor null
        */
    }

    public static void exThree() {
        /*
            For String language = "Java";, answer:

            What is the length?
                --> 4
            What is the index of the first character?
                --> 0
            What is the index of the last character?
                --> 3
            What does charAt(2) return?
                --> v
        */
    }

    public static void exFour() {
        String firstName = "Sakib";
        String lastName = "Sami";
        // expected output --> Full name: Sakib Sami
        System.out.println("Full name: " + firstName + " " + lastName);
    }

    public static void exFive() {
        // normalize Text to MD Sakib
        String rawName = "   md sakib   ";
        String strippedName = rawName.strip();
        String capitalizedName = strippedName.toUpperCase();

        System.out.println(capitalizedName);
    }

    public static void exSix() {
        // compare strings
        String firstValue = "Java";
        String secondValue = "java";

        System.out.println("Equals check, will not be equal: " + firstValue.equals(secondValue));
        System.out.println("Equals check without case, will be equal: " + firstValue.equalsIgnoreCase(secondValue));

    }

    public static void exSeven() {
        //  Fix the Immutability Issue
        // String language = "java";
        // language.toUpperCase();
        // System.out.println(language);

        String language = "java";
        language = language.toUpperCase();
        System.out.println(language);
    }

    public static void exEight() {
        // escape sequnce
        // one string should produce
        // Course: "Java Foundation"
        // Path: C:\Java\Projects

        String output = "Course: \"Java Foundation\"\nPath: C:\\Java\\Projects";
        System.out.println(output);
    }

    public static void exNine() {
        // using text blocks
        String outputBlock = """
                Course: Java and OOP Foundation
                Language: Bangla
                Level: Beginner
                """;
        System.out.println(outputBlock);
    }
}
