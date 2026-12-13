public class Main {

    public static void main(String[] args) {
        Main.exFive();
    }

    public static void exOne() {
        int studentAge = 0;
        float courseLessonCount = 0.0F;
        long fiveBillionUsers = 5000000000L;
        double averageMark = 3.5D;
        char grade = 'A';
        boolean userIsActive = true;
        double fileSizeInBytes = 3800D;
        float temperature = 28.5F;
        int maxLoginAttempts = 5;
        char banglaLetter = 'অ';
    }

    public static void exTwo() {
        // 100 --> int
        // 100L --> long
        // 10.5 --> double
        // 10.5F --> float
        // 'A' --> char
        // true --> boolean
    }

    public static void exThree() {
        byte age = 25;
        short value = 200; // byte to short
        int lessonCount = 120;
        long population = 8_000_000_000L;
        float temperature = 36.5F;
        double average = 81.67;
        String grade = "A"; // char to String
        boolean available = true;
        int active = 1; // boolean to int
    }

    public static void exFour() {
        /*
        int firstResult = 5 / 2;
        double secondResult = 5 / 2;
        double thirdResult = 5.0 / 2;
        System.out.println(firstResult);
            --> 2
        System.out.println(secondResult);
            --> 2
        System.out.println(thirdResult);
            --> 2.5
        * */
    }

    public static void exFive() {
        // long total = 2_000_000_000 + 2_000_000_000; correct code so result is 4000000000
        long total = 2_000_000_000L + 2_000_000_000L;
        System.out.println(total);
    }
}
