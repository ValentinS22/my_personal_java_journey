package progress;

public class FullCompletionPolicy implements CompletionPolicy{


    @Override
    public boolean isCompleted(int progressPercent) {
        return progressPercent == 100;
    }

    @Override
    public String getDescription() {
        return "Requires 100% to be completed";
    }
}
