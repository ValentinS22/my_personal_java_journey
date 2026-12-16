public class Course {

    String title;
    int lessonCount;
    boolean published;

    boolean canBePublished() {
        return (title != null && !title.isBlank() && lessonCount > 0);
    }
}
