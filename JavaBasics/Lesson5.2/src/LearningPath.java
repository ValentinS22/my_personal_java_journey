import java.util.ArrayList;
import java.util.List;

public final class LearningPath {

    private ArrayList<Course> path;

    public LearningPath(List<Course> path) {
        if (path == null) {
            throw new IllegalArgumentException("Path is required.");
        }
        this.path = new ArrayList<Course>(path);
    }

    public List<Course> getPath() {
        return List.copyOf(path);
    }

    public boolean addCourse(Course course) {
        if (course == null) {
            return false;
        } else {
            boolean duplicateCourseIdFound = false;
            for (Course pathCourse : path) {
                if (pathCourse.getId() == course.getId()) {
                    duplicateCourseIdFound = true;
                    break;
                }
            }
            if (duplicateCourseIdFound) {
                return false;
            } else {
                this.path.add(course);
            }
        }
    }
}
