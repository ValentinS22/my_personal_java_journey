package content;

public class ArticleLesson extends ContentItem implements Downloadable{

    private final long wordCount;
    private final String url;

    public ArticleLesson(long ID, String title, long wordCount, String url) {
        super(ID, title, false);
        if(url == null || url.isBlank()) {
            throw new IllegalArgumentException("Url is required.");
        }
        if(wordCount <= 0) {
            throw new IllegalArgumentException("Word count needs to be positive.");
        }

        this.url = url;
        this.wordCount = wordCount;
    }

    @Override
    public int calculateEstimatedMinutes() {
        return (int)((double)this.wordCount / 200D);
    }

    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    protected boolean isReady() {
        return url.startsWith("https://");
    }

    @Override
    public String getDownloadUrl() {
        return url;
    }
}
