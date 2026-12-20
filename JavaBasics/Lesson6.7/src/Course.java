public final class Course {
    private final String title;
    private final long price;

    Course(String title, long price) {
        this.title = title;
        this.price = price;
    }

    String getTitle() {
        return title;
    }

    long getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return title + " " + price;
    }
}