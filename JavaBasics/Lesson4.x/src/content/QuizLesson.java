package content;

public class QuizLesson extends ContentItem {

    private int questionCount;
    private int passingScore;

    public QuizLesson (long id, String title, int questionCount, int passingScore){
        super(id, title);
        if(questionCount <= 0) {
            throw new IllegalArgumentException("Question count needs to be at least 1.");
        }
        if(passingScore < 0 || passingScore > 100) {
            throw new IllegalArgumentException("Passing score needs to be between 0 and 100.");
        }
        this.questionCount = questionCount;
        this.passingScore = passingScore;
    }

    @Override
    public int calculateEstimatedMinutes() {
        return questionCount * 3;
    }

    @Override
    public String getContentType() {
        return "QUIZ";
    }
}
