import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Main {

    public static void main(String[] args) {
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("Java Basics", 1500));
        courses.add(new Course("Spring Boot", 2000));
        courses.add(new Course("Docker", 1200));
        courses.add(new Course("Algorithms", 1800));
        courses.add(new Course("Kubernetes", 2500));
        courses.add(new Course("Git", 500));

        System.out.println(mostExpensive(courses, 10));
    }

    static List<Course> mostExpensive(List<Course> courses, int k) {
        PriorityQueue<Course> coursesQueue =
                new PriorityQueue<>(Comparator.comparing(Course::getPrice).reversed());
        coursesQueue.addAll(courses);
        List<Course> kMostExpensiveCourses = new ArrayList<>();
        for(int i=0; i < k; i++) {
            kMostExpensiveCourses.add(coursesQueue.poll());
        }
        return kMostExpensiveCourses;
    }
}
