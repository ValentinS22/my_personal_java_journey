/*
    Create two contstructors:
    Course(String title, int totalLessons)
    Course(String title, int totalLessons, long priceInPaisa)
 */

public class Course {
    String title;
    int totalLessons;
    long priceInPaisa;

    public Course(String title, int totalLessons) {
        this(title, totalLessons, 0);
    }

    public Course(String title, int totalLessons, long priceInPaisa) {
        if(title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required and cannot be blank.");
        }
        if(totalLessons <= 0) {
            throw new IllegalArgumentException("Total lessons needs to be greater then 0");
        }
        if(priceInPaisa < 0) {
            throw new IllegalArgumentException("Price in Paisa needs to be at least 0");
        }
        this.title = title.strip();
        this.totalLessons = totalLessons;
        this.priceInPaisa = priceInPaisa;
    }
}
