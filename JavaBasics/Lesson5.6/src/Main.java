import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) {
        peOne();
        System.out.println("———————————————");
        peTwo();
        System.out.println("———————————————");
    }

    static void peOne() {
        Deque<Integer> values = new ArrayDeque<>();
        // use front and back insertion
        values.addFirst(20);
        values.addFirst(10);
        values.addLast(30);
        System.out.println(values);
    }

    static void peTwo() {
        // remove from both ends 10 and 40 use safe nullable removal methods
        Deque<Integer> values = new ArrayDeque<>();
        values.add(10);
        values.add(20);
        values.add(30);
        values.add(40);
        System.out.println(values);
        values.pollFirst();
        values.pollLast();
        System.out.println(values);
    }

    // pe three
    // return most recent action
    static String undo(Deque<String> history) {
        if(history.isEmpty()) {
            return "Nothing to undo";
        } else {
            return history.pop();
        }
    }

    // pe four
    // FIFO with Deque
    static void processAll(Deque<String> tasks) {
        while(!tasks.isEmpty()) {
            System.out.println(tasks.pollFirst());
        }
    }

    // pe five
    // add x amount of recent items to the front, max size 3, oldest item is removed form the back
    static void addRecent(Deque<String> recent, String item) {
        recent.addFirst(item);
        if(recent.size() > 1) {
            do {
                recent.removeLast();
            } while (recent.size() > 3);
        }
    }
}
