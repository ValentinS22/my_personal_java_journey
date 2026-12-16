package com.tarkev;

import com.tarkev.course.Course;
import com.tarkev.enrollment.Enrollment;
import com.tarkev.learner.Learner;

public class Main {

    public static void main(String[] args) {
        Learner myLearner = new Learner(1, "a", " NUR@Example.com ");
        Course myCourse = new Course("java", "Java for dummys", 20);

        myCourse.publish();

        Enrollment myEnrollment = new Enrollment(myLearner, myCourse);

        myEnrollment.completeLessons(20);
        System.out.println(myEnrollment.isCompleted());


    }
}
