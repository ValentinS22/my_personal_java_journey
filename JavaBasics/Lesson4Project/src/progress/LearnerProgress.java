package progress;

import content.ContentItem;

public class LearnerProgress {

    private String learnerName;
    private ContentItem content;
    private CompletionPolicy policy;

    private int progressPercentage;

    public LearnerProgress(String learnerName, ContentItem content, CompletionPolicy policy) {
        if(learnerName == null || learnerName.isBlank()) {
            throw new IllegalArgumentException("Learner name is required");
        }
        if(content == null) {
            throw new IllegalArgumentException("Content is required");
        }
        if(policy == null) {
            throw new IllegalArgumentException("Policy is required");
        }

        this.learnerName = learnerName;
        this.content = content;
        this.policy = policy;
        this.progressPercentage = 0;
    }

    public boolean updateProgress(int newProgressPercentage) {
        if (newProgressPercentage < 0 || newProgressPercentage > 100) {
            return false;
        }

        if (newProgressPercentage < progressPercentage) {
            return false;
        }

        progressPercentage = newProgressPercentage;
        return true;
    }

    public boolean isCompleted() {
        return policy.isCompleted(progressPercentage);
    }

    public String createSummary() {
        return learnerName + " completed " + progressPercentage + "% of "
                + content.getTitle() + ". " + policy.getDescription() + ".";
    }

    public int getProgressPercentage() {
        return progressPercentage;
    }

    public ContentItem getContent() {
        return content;
    }
}
