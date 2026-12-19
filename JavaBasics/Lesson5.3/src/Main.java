import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        Set<String> testSet = new HashSet<>();
        System.out.println("Add JAVA: " + addCourseCode(testSet,"JAVA"));
        System.out.println("Add OOP: " + addCourseCode(testSet,"OOP"));
        System.out.println("Add another JAVA: " + addCourseCode(testSet,"JAVA"));
        System.out.println(testSet);
    }


    // pe one
    static boolean addCourseCode(Set<String> courseCodes, String courseCode) {
        if(courseCodes == null || courseCode == null || courseCode.isBlank()) {
            return false;
        }
        boolean courseCodesHasInvalidValue = false;
        for(String code:courseCodes) {
            if(code == null || code.isBlank()) {
                courseCodesHasInvalidValue = true;
                break;
            }
        }
        if(courseCodesHasInvalidValue) {
            return false;
        } else {
            return courseCodes.add(courseCode.strip().toUpperCase());
        }
    }
}
