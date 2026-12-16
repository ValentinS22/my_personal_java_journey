public class Enrollment {

    private final Course course;
    private final Learner learner;

    private int completedLessons;

    public Enrollment(Learner learner, Course course) {
        if(learner == null) {
            throw new IllegalArgumentException("Learner is required.");
        }
        if(course == null) {
            throw new IllegalArgumentException("Course is required.");
        }

        this.learner = learner;
        this.course = course;
        this.completedLessons = 0;
    }

    public int getRemainingLessons() {
       return (this.course.getTotalLessons() - this.completedLessons);
    }

}
