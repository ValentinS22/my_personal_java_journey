public class Main {

    public static void main(String[] args) {
        //peOne();
        peTwo();
        peThree();
    }

    static void peOne() {
        Course c = new Course();
        c.lessonCount = 1;
        c.title = "JDK 21";
        System.out.println(c.canBePublished());
    }

    static void peTwo() {
        Course javaOop = new Course();
        Course backendSpringBoot = new Course();
        javaOop.title = "Java and OOP Foundation";
        javaOop.lessonCount = 12;
        backendSpringBoot.title = "Backend Development with Spring Boot";
        backendSpringBoot.lessonCount = 9;

        System.out.println(javaOop.title + " has " + javaOop.lessonCount + " lessons.");
        System.out.println(backendSpringBoot.title + " has " + backendSpringBoot.lessonCount + " lessons.");
    }

    static void peThree() {
        Enrollment enrollmentOne = new Enrollment();
        enrollmentOne.learnerName = "Sakib";
        enrollmentOne.completedLessons = 18;
        enrollmentOne.totalLessons = 20;

        System.out.println("Enrollment of %s has %d%% progess with %d/%d lessons.".formatted(enrollmentOne.learnerName, (int)((double)enrollmentOne.completedLessons / (double)enrollmentOne.totalLessons * 100D), enrollmentOne.completedLessons, enrollmentOne.totalLessons));
    }
}
