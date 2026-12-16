package com.tarkev.course;

public class Course {

    private static final int MAX_TITLE_LENGTH = 150;
    private static int totalCoursesCount = 0;

    private final CourseCode code;
    private String title;
    private int totalLessons;
    private long priceInPaisa;

    public static int getTotalCoursesCount() {
        return totalCoursesCount;
    }

    public CourseCode getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getTotalLessons() {
        return totalLessons;
    }

    public long getPriceInPaisa() {
        return priceInPaisa;
    }

    public boolean isPublished() {
        return published;
    }

    private boolean published;

    public Course(String code, String title, int totalLessons) {
        this(code, title, totalLessons, 0L);
    }

    public Course(String code, String title, int totalLessons, long priceInPaisa) {
        if(title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }
        if(isTitleExceedingRange(title.strip())) {
            throw new IllegalArgumentException("Title is too long. (Maximum 150 characters without leading and trailing whitespace)");
        }
        if(totalLessons <= 0) {
            throw new IllegalArgumentException("Total lessons need to be at least 1.");
        }
        if(priceInPaisa < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.code = new CourseCode(code);
        this.title = title.strip();
        this.totalLessons = totalLessons;
        this.priceInPaisa = priceInPaisa;
        this.published = false;

        totalCoursesCount++;
    }

    public boolean publish() {
        if(this.published) {
           return false;
        } else {
            this.published = true;
            return true;
        }
    }

    public boolean changeTitle(String title) {
        if(this.published) {
           return false;
        }
        if(title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }
        if(isTitleExceedingRange(title.strip())) {
            throw new IllegalArgumentException("Title is too long. (Maximum 150 characters without leading and trailing whitespace)");
        }
        this.title = title.strip();
        return true;
    }

    public boolean isFree() {
        return this.priceInPaisa == 0L;
    }

    @Override
    public boolean equals(Object other) {
        if(this == other) {
            return true;
        }

        if (other == null || getClass() != other.getClass()) {
            return false;
        }

        Course otherCourse = (Course) other;

        return this.code.equals(otherCourse.code);
    }

    private static boolean isTitleExceedingRange(String title) {
        return title.length() > MAX_TITLE_LENGTH;
    }

    public static int getTotalCoursesCreated() {
        return totalCoursesCount;
    }
}
