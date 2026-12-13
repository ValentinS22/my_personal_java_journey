public class Main {
    public static void main(String[] args) {
        Main.exThree();
    }

    public static void exOne() {
        /*
        Classify each conversion in either widening or narrowing:

        byte → int --> widening
        int → long --> widening
        long → int --> narrowing
        float → double --> widening
        double → int --> narrowing
        char → int --> widening
        int → char --> explicit cast
        * */
    }

    public static void exTwo() {
        /*
        Use casting to produce a decimal average. Wrong:

            int totalMarks = 250;
            int subjectCount = 3;
            double average = totalMarks / subjectCount;
        * */

        int totalMarks = 250;
        int subjectCount = 3;
        double average = (double)totalMarks / (double)subjectCount;
        System.out.println(average);
    }

    public static void exThree() {
        /*
        For char letter = 'A';, do the following:

        Get the integer code from the char
        Create a char from integer 66
        * */
        char letter = 'A';
        System.out.println("Char A as integer code: " + (int) letter);
        System.out.println("Char from int 66: " + (char) 66);
    }

    public static void exFour() {
        // Parse each value into the appropriate type:

        String ageText = "30";
        String populationText = "8000000000";
        String scoreText = "85.5";
        String activeText = "true";

        int ageTextFixed = Integer.parseInt(ageText);
        long populationTextFixed = Long.parseLong(populationText);
        double scoreTextFixed = Double.parseDouble(scoreText);
        boolean activeTextFixed = Boolean.parseBoolean(activeText);
    }

    public static void exFive() {
        // Normalize before parsing, expected output 10, should be multiplied by 2 for the result
        String quantityText = "   5   ";

        int result = 2 * Integer.parseInt(quantityText.strip());
    }

    public static void exSix() {
        //Convert the following values to String

        int age = 30;
        double score = 85.5;
        boolean active = true;
        char grade = 'A';

        System.out.println(String.valueOf(age));
        System.out.println(String.valueOf(score));
        System.out.println(String.valueOf(active));
        System.out.println(String.valueOf(grade));
    }
}
