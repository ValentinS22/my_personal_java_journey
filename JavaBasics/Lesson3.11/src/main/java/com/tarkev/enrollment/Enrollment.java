package com.tarkev.enrollment;

import com.tarkev.course.Course;
import com.tarkev.learner.Learner;

public class Enrollment {
    private final Learner learner;
    private final Course course;
    private boolean active;
    private int completedLessons;


    public Enrollment(Learner learner, Course course) {
        if(learner == null || course == null) {
            throw new IllegalArgumentException("Both Learner and Course are required.");
        }
        if(!course.isPublished()) {
            throw new IllegalArgumentException("Enrollment is only available for published courses.");
        }

        this.learner = learner;
        this.course = course;
        this.active = true;
        this.completedLessons = 0;
    }

    public boolean completeLessons(int count) {
        if(!this.active) {
            return false;
        }
        if(count <= 0) {
           return false;
        }
        if(count > this.calculateRemainingLessons()) {
            return false;
        }
        this.completedLessons += count;
        return true;
    }

    public boolean completeLesson() {
        return this.completeLessons(1);
    }

    public boolean cancel() {
        if(!this.active) {
            return false;
        }
        if(this.isCompleted()) {
            return false;
        }
        this.active = false;
        return true;
    }

    public float calculateProgress() {
        return ((float)this.completedLessons/(float)this.course.getTotalLessons())*100;
    }

    public int calculateRemainingLessons() {
        return this.course.getTotalLessons() - this.completedLessons;
    }

    public boolean isCompleted() {
        return this.calculateRemainingLessons() == 0;
    }
}
