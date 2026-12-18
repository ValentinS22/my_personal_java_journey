package progress;

public class ThresholdCompletionPolicy implements CompletionPolicy{

    private int requiredCompletionPercentage;

    public ThresholdCompletionPolicy(int requiredCompletionPercentage) {
        if(requiredCompletionPercentage <= 0 || requiredCompletionPercentage > 100) {
            throw new IllegalArgumentException("Completion percentage needs to be between 0 and 100");
        }

        this.requiredCompletionPercentage = requiredCompletionPercentage;
    }

    @Override
    public boolean isCompleted(int progressPercent) {
        return progressPercent >= requiredCompletionPercentage;
    }

    @Override
    public String getDescription() {
        return "Requires at least %d%% to complete".formatted(this.requiredCompletionPercentage);
    }
}
