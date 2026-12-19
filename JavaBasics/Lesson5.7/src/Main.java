import java.util.*;

public class Main {

    public static void main(String[] args) {
        peOne();
    }

    static void peOne() {
        List<String> names = new ArrayList<>();
        names.add("Subu");
        names.add("Sumu");
        names.add("Jade");
        names.add("JD");
        names.add("Eve");

        System.out.println(names);

        Iterator<String> iterator = names.iterator();
        while(iterator.hasNext()) {
            String element = iterator.next();
            if(element == null || element.isBlank() || element.length() < 3) {
                iterator.remove();
            }
        }
        System.out.println(names);
    }

    // pe two
    static String findText(List<String> texts, String text) {
        Iterator<String> iter = texts.iterator();
        while(iter.hasNext()) {
            String elem = iter.next();
            if(elem == null) {
                continue;
            }
            if(elem.equals(text)) {
                return elem;
            }
        }
        return null;
    }

    // pe three
    static List<Course> findFreeCourses(List<Course> courses) {
        if(courses == null) {
            return List.of();
        }
        ArrayList<Course> freeCourses = new ArrayList<Course>();
        Iterator<Course> iterator = courses.iterator();
        while(iterator.hasNext()) {
            Course course = iterator.next();
            if(course.getPriceInPaisa() == 0) {
                freeCourses.add(course);
            }
        }
        return List.copyOf(freeCourses);
    }

    // pe four
    static List<Long> extractCourseIds(List<Course> courses) {
        if(courses == null) {
            return List.of();
        }
        ArrayList<Long> courseIds = new ArrayList<>();
        for(Course course:courses) {
            if(course != null) {
                courseIds.add(course.getId());
            }
        }
        return List.copyOf(courseIds);
    }

}
