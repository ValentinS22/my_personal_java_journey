package content;

public class AudioLessons extends ContentItem {

    private final String audioUrl;
    private final int durationInMinutes;

    public AudioLessons(long id, String title, String audioUrl, int durationInMinutes) {
        super(id, title);
        if (audioUrl == null || audioUrl.isBlank()) {
            throw new IllegalArgumentException("Audio URL is required.");
        }

        if (durationInMinutes <= 0) {
            throw new IllegalArgumentException(
                    "Audio duration must be positive.");
        }

        this.audioUrl = audioUrl.strip();
        this.durationInMinutes = durationInMinutes;
    }

    @Override
    public int calculateEstimatedMinutes() {
        return this.durationInMinutes;
    }

    @Override
    public String getContentType() {
        return "AUDIO";
    }
}
