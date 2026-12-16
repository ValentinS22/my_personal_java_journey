
/*
Constructor rules:

title is required
title cannot be blank
totalLessons > 0
priceInPaisa >= 0
Stored title should be stripped
 */
public class Course {

    String title;
    int totalLessons;
    long priceInPaisa;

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
