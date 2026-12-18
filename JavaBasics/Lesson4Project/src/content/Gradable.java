package content;

public interface Gradable {
    int calculateScore(int correctAnswers);

    boolean hasPassed(int correctAnswers);
}
