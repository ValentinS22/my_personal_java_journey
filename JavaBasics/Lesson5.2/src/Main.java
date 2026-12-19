import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        peOne();

        peThree();
    }

    static void peOne() {
        List<String> learners = new ArrayList<>();
        learners.add("Subu");
        learners.add("Sumu");
        learners.add(1, "Nur");
        learners.set(learners.size() -1, "Jalisa");
        learners.remove(2);
        for(int i=0; i < learners.size(); i++) {
            System.out.println(learners.get(i) + " at index " + i);
        }
    }

    // pe two
    static String getLearnerOrDefault(List<String> learners, int index, String defaultValue) {
        if(learners == null || index < 0 || index >= (learners.size())) {
            return defaultValue;
        } else {
            return learners.get(index);
        }
    }

    static void peThree() {
        // Remove 20 not an index
        List<Integer> scores = new ArrayList<>(List.of(10, 20, 30));
        System.out.println(scores);
        scores.remove(Integer.valueOf(20));
        System.out.println(scores);
    }

    // pe four
    static boolean containsLearner(List<String> learners, String learnerName) {
        if(learners == null || learnerName == null) {
            return false;
        } else {
            List<String> saveList = List.copyOf(learners);
            return saveList.contains(learnerName);
        }
    }

}
