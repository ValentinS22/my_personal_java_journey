package content;

public abstract class ContentItem {

    private long ID;
    private String title;
    private boolean published;

    public ContentItem(long ID, String title, boolean published) {
        if(ID <= 0) {
            throw new IllegalArgumentException("ID needs to be positive.");
        }
        if(title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required.");
        }

        this.ID = ID;
        this.title = title.strip();
        this.published = published;
    }

    public long getID() {
        return ID;
    }

    public String getTitle() {
        return title;
    }

    public boolean isPublished() {
        return published;
    }

    public abstract int calculateEstimatedMinutes();

    public abstract String getContentType();

    protected abstract boolean isReady();

    public final boolean publish() {
        if(this.published || !isReady()) {
            return false;
        } else {
            this.published = true;
            return true;
        }
    }

    @Override
    public String toString() {
        return "ContentItem{id=" + ID + ", title='" + title + "', type="
                + getContentType() + ", estimatedMinutes="
                + calculateEstimatedMinutes() + ", published=" + published + '}';
    }
}
