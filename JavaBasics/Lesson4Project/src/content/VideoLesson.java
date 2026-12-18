package content;

public class VideoLesson extends ContentItem implements Downloadable{

    private final String url;
    private final int duration;

    public VideoLesson(long ID, String title, String url, int duration) {
        super(ID, title, false);
        if(url == null || url.isBlank()) {
            throw new IllegalArgumentException("Url is required.");
        }
        if(duration <= 0) {
            throw new IllegalArgumentException("Duration needs to be positive.");
        }

        this.url = url;
        this.duration = duration;
    }

    public String getUrl() {
        return url;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public int calculateEstimatedMinutes() {
        return this.duration;
    }

    @Override
    public String getContentType() {
        return "VIDEO";
    }

    @Override
    public boolean isReady() {
        return url.startsWith("https://");
    }

    @Override
    public String getDownloadUrl() {
        return url;
    }
}
