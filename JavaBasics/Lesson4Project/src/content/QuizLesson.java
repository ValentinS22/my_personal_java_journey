package content;

public class QuizLesson extends ContentItem implements Gradable{

    private int questionCount;
    private int passingScore;

    public QuizLesson(long ID, String title, int questionCount, int passingScore) {
        super(ID, title, false);
        if(questionCount < 0) {
            throw new IllegalArgumentException("Question count needs to be at least 0.");
        }
        if(passingScore < 0 || passingScore > 100) {
            throw new IllegalArgumentException("Passing score needs to be between 0 and 100.");
        }

        this.questionCount = questionCount;
        this.passingScore = passingScore;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    public void setQuestionCount(int questionCount) {
        if(questionCount >= 0) {
            this.questionCount = questionCount;
        }
    }

    public int getPassingScore() {
        return passingScore;
    }

    public void setPassingScore(int passingScore) {
        if(passingScore >= 0 && passingScore <= 100) {
            this.passingScore = passingScore;
        }
    }

    @Override
    public int calculateEstimatedMinutes() {
        return questionCount * 2;
    }

    @Override
    public String getContentType() {
        return "QUIZ";
    }

    @Override
    protected boolean isReady() {
        return questionCount > 0;
    }

    @Override
    public int calculateScore(int correctAnswers) {
        return correctAnswers * 100 / this.questionCount;
    }

    @Override
    public boolean hasPassed(int correctAnswers) {
        return (calculateScore(correctAnswers) >= passingScore);
    }
}
