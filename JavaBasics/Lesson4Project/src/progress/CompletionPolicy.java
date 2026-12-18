package progress;

public interface CompletionPolicy {

    boolean isCompleted(int progressPercent);

    String getDescription();
}
