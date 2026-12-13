import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {
        GradeCalculator.startCalculator();
    }

    static Scanner scanner = new Scanner(System.in);
    static final int MENU_STUDENT_RESULT = 1;
    static final int MENU_GRADE_RULES = 2;
    static final int MENU_SENTINEL = 3;

    static final int MINIMAL_MARK_FOR_PASSING = 40;

    public static void startCalculator() {
        // start menu
        menuLoop:
        while(true) {
            System.out.println("""
                    === Grade Calculator ===
                    
                    1. Calculate student result
                    2. View grade rules
                    3. Exit
                    """);
            System.out.print("Choose an option: ");
            int menuSelection = Integer.parseInt(scanner.nextLine().strip());
            switch(menuSelection) {
                case MENU_STUDENT_RESULT -> GradeCalculator.calculateStudentResult();
                case MENU_GRADE_RULES -> GradeCalculator.viewGradeRules();
                case MENU_SENTINEL -> {
                    break menuLoop;
                }
                default -> System.out.println("Invalid input, please retry...");
            }
        }
        System.out.println("Thank you for using the grade calculator ^_^");
    }

    static String studentName = "";
    static int subjectCount = 0;
    static int[] subjectMarks;

    public static void calculateStudentResult() {
        // read students name
        while(true) {
            System.out.print("\nPlease enter the students name: ");
            String tempName = scanner.nextLine();
            if(!tempName.isBlank()) {
                studentName = tempName.strip();
                break;
            } else {
                System.out.println("A name that is neither empty nor blank is required!");
            }
        }
        // read subject count
        while(true) {
            System.out.print("Please enter the students subject count (decimal 1-10): ");
            String tempInput = scanner.nextLine();
            if(tempInput.isBlank()) {
                System.out.println("The subject count is not allowed to be empty or blank!");
            } else {
                int tempCount = Integer.parseInt(tempInput.strip());
                if(tempCount > 0 && tempCount <= 10) {
                    subjectCount = tempCount;
                    break;
                } else {
                    System.out.println("The subject count is invalid. Try again!");
                }
            }
        }
        // read subject marks
        subjectMarks = new int[subjectCount];
        int totalMark = 0;
        for(int i=1; i <= subjectCount; i++) {
            while(true) {
                System.out.print("Please enter the students mark (0 to 100) for subject " + i + ": ");
                String tempInput = scanner.nextLine();
                if(tempInput.isBlank()) {
                    System.out.println("The subjects mark is not allowed to be empty or blank!");
                } else {
                    int tempMark = Integer.parseInt(tempInput.strip());
                    if (tempMark >= 0 && tempMark <= 100) {
                        subjectMarks[(i - 1)] = tempMark;
                        totalMark += tempMark;
                        break;
                    } else {
                        System.out.println("The mark for the subject is invalid. Try again!");
                    }
                }
            }
        }
        // write student result
        double averageMark = ((double)totalMark / (double)subjectCount);
        int highestMark = 0;
        int lowestMark = 100;
        int failedSubjectsCount = 0;
        for (int mark: subjectMarks) {
            if(mark > highestMark) {
                highestMark = mark;
            }
            if(mark < lowestMark) {
                lowestMark = mark;
            }
            if(mark < MINIMAL_MARK_FOR_PASSING) {
                failedSubjectsCount++;
            }
        }

        char grade;
        if(failedSubjectsCount > 0) {
            grade = 'F';
        } else {
            if(averageMark <= 100 && averageMark >= 80) {
                grade = 'A';
            } else if(averageMark >= 70) {
                grade = 'B';
            } else if(averageMark >= 60) {
                grade = 'C';
            } else if(averageMark >= 50) {
                grade = 'D';
            } else if(averageMark >= MINIMAL_MARK_FOR_PASSING) {
                grade = 'E';
            } else {
                grade = 'F';
            }
        }

        String resultMessage = "";
        if (grade == 'F') {
            resultMessage = "Failed";
        } else {
            resultMessage = "Passed";
        }

        String performanceMessage = "";
        switch(grade) {
            case 'A' -> performanceMessage = "Excellent performance";
            case 'B' -> performanceMessage = "Very good performance";
            case 'C' -> performanceMessage = "Good performance";
            case 'D' -> performanceMessage = "Satisfactory performance";
            case 'E' -> performanceMessage = "Passed, but improvement is needed";
            case 'F' -> performanceMessage = "One or more subjects were failed";
            default -> performanceMessage = "Invalid grade detected!!!!";
        }

        System.out.printf(
                """
                        === Student Result ===
                        Student: %s
                        Subjects: %d
                        Total marks: %d out of %d
                        Average mark: %.1f
                        Highest mark: %d
                        Lowest mark: %d
                        Passed subjects: %d
                        Failed subjects: %d
                        Grade: %s
                        Result: %s
                        Performance: %s
                        
                        """,
                studentName,
                subjectCount,
                totalMark,
                (subjectCount * 100),
                averageMark,
                highestMark,
                lowestMark,
                (subjectCount - failedSubjectsCount),
                failedSubjectsCount,
                grade,
                resultMessage,
                performanceMessage
);
    }

    public static void viewGradeRules() {
        System.out.println("""
                If one or more subjects are failed the total grade is 'F'.
                If no subjects are failed the grade follows the average mark
                —————————————————————
                | 80-100| Grade 'A' |
                | 70-79 | Grade 'B' |
                | 60-69 | Grade 'C' |
                | 50-59 | Grade 'D' |
                | 40-49 | Grade 'E' |
                |  0-39 | Grade 'F' |
                —————————————————————
                """);
    }
}
