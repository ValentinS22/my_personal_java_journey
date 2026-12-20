import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        peOne();
        System.out.println("---------------");
        peTwo();
        System.out.println("---------------");
        peThree();
    }

    static void peOne() {
        // sort list in natural order
        List<String> names = new ArrayList<>(List.of("Sumu", "Sakib", "Nur"));
        System.out.println("Unsorted names list: " + names);
        names.sort(Comparator.naturalOrder());
        System.out.println("Sorted names list: " + names);
    }

    static void peTwo() {
        // Sort price descending for a list of course
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("b", "B", 300));
        courses.add(new Course("a", "A", 500));
        courses.add(new Course("d", "D", 250));
        courses.add(new Course("h", "H", 50));
        courses.add(new Course("e", "E", 900));
        courses.add(new Course("c", "C", 700));
        courses.add(new Course("f", "F", 100));
        courses.add(new Course("g", "G", 5000));
        System.out.println("Unsorted courses: ");
        for(Course course:courses) {
            System.out.println(course);
        }
        courses.sort(Comparator.comparingLong(Course::getPriceInPaisa).reversed());
        System.out.println("Sorted by price descending courses: ");
        for(Course course:courses) {
            System.out.println(course);
        }
    }

    static void peThree() {
        // sort a list of course by title and then by code
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("b", "B", 300));
        courses.add(new Course("a", "A", 500));
        courses.add(new Course("d", "D", 250));
        courses.add(new Course("h", "H", 50));
        courses.add(new Course("e", "E", 900));
        courses.add(new Course("c", "C", 700));
        courses.add(new Course("f", "F", 100));
        courses.add(new Course("g", "G", 5000));
        System.out.println("Unsorted courses: ");
        for(Course course:courses) {
            System.out.println(course);
        }
        courses.sort(Comparator.comparing(Course::getTitle).thenComparing(Course::getCode));
        System.out.println("Sorted courses by title then code: ");
        for(Course course:courses) {
            System.out.println(course);
        }
    }

}
