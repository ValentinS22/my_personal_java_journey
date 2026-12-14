import java.util.Arrays;

public class Gradebook {
    /*
        Build a small gradebook
        Requirements:
        - A method average(int[] row) returns the average of one learner's scores as a double.
        - A method averages(int[][] scores) returns a new double[] with one average per learner, built by calling average().
        - A method bestLearnerIndex(int[][] scores, int column) returns the row index of the highest score in one course.
        - main prints every learner's scores and average, then the highest score per course with the learner's name, then the averages in ascending order.
        - The averages are sorted with Arrays.sort() on a copy, so the original averages, which still line up with the names, stay in learner order.
        - No method contains the number 4 as a size. Loops use length, so the program still works if a learner or a course is added.
     */

    public static void main(String[] args) {
        String[] learners = {"Sakib", "Nur", "Subu", "Sumu"};
        String[] courses = {"Java", "SQL", "Git", "Web"};
        int[][] scores = {{80,90,85,85}, {70,95,87,78}, {91,80,96,88}, {60,75,72,92}};

        // learners overview
        for(int i=0; i < scores.length; i++) {

            System.out.println(learners[i] + ": " + Arrays.toString(scores[i]).replace("[", "").replace("]", "").replace(",", "") + " | average " + average(scores[i]));
        }
        // courses best
        for (int i=0; i < courses.length; i++) {
            int bestLearnerForCourse = bestLearnerIndex(scores, i);

            System.out.println("Best in " + courses[i] + ": " + learners[bestLearnerForCourse] + " (" + scores[bestLearnerForCourse][i] +  ")");
        }
        // averages sorted
        double[] avg = averages(scores);
        double [] averagesSorted = Arrays.copyOf(avg, avg.length);
        Arrays.sort(averagesSorted);
        System.out.println("Averages, sorted: " + Arrays.toString(averagesSorted));
        // averages learner order
        System.out.println("Averages, learner order: " + Arrays.toString(avg));
    }

    static double average(int[] row) {
        int sum = 0;
        for(int score:row) {
            sum += score;
        }
        return (double)sum / (double)row.length;
    }

    static double[] averages(int[][] scores) {
        double[] rowAverages = new double[scores.length];
        for(int i=0; i < scores.length; i++) {
            rowAverages[i] = average(scores[i]);
        }
        return rowAverages;
    }

    static int bestLearnerIndex(int[][] scores, int column) {
        int bestLearnerRowIndex = 0;
        for(int i=0; i < scores.length; i++) {
            if(scores[i][column] > scores[bestLearnerRowIndex][column]) {
                bestLearnerRowIndex = i;
            }
        }
        return bestLearnerRowIndex;
    }
}
