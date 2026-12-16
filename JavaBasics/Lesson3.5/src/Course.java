/*
    Create a Course class with the fields title, priceInPaisa, totalLessons and published.

    Requirements:
    Fields must be private
    The constructor validates the title
    priceInPaisa cannot be negative
    totalLessons > 0
    There must be a publish() method
    There must not be a direct setPublished()

    Exersice 2:
    Replace these generic setters with meaningful behavior:
    setCompletedLessons
    setActive
    setPublished
    setPriceInPaisa
 */

public class Course {
    private String title;
    private int totalLessons;
    private int completedLessons;
    private long priceInPaisa;
    private boolean published;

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
        this.completedLessons = 0;
        this.totalLessons = totalLessons;
        this.priceInPaisa = priceInPaisa;
        this.published = false;
    }

    public void setPublished() {
        this.published = true;
    }

    public void setPriceInPaisa(long price) {
        if(price < 0) {
            throw new IllegalArgumentException("Price in Paisa needs to be at least 0");
        }
        this.priceInPaisa = price;
    }

    public void setCompletedLessons(int completedLessons) {
        if(completedLessons > 0 && completedLessons <= this.totalLessons) {
            this.completedLessons = completedLessons;
        } else {
            throw new IllegalArgumentException("completedLessons need be greater then 0 and smaller or equal to totalLessons.");
        }
    }
}
