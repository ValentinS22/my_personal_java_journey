import java.util.ArrayDeque;
import java.util.Queue;

public class Main {

    public static void main(String[] args) {
        peOne();
        System.out.println("————————————————");
        peTwo();
        System.out.println("————————————————");
        Queue<String> coursesWork = new ArrayDeque<>();
        coursesWork.offer("Java");
        coursesWork.offer("Backend");
        coursesWork.offer("System Design");
        System.out.println("Queue size before printing all: " + coursesWork.size());
        printQueue(coursesWork);
        System.out.println("Queue size after printing all: " + coursesWork.size());
    }

    static void peOne() {
        Queue<String> coursesWork = new ArrayDeque<>();
        coursesWork.offer("Java");
        coursesWork.offer("Backend");
        coursesWork.offer("System Design");

        while(!coursesWork.isEmpty()) {
            System.out.println(coursesWork.poll());
        }
    }

    static void peTwo() {
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("First");
        queue.offer("Second");
        System.out.println("Queue length: " + queue.size());
        System.out.println("Peeking: " + queue.peek());
        System.out.println("Queue length: " + queue.size());
    }

    // pe three
    static String processNext(Queue<String> queue) {
        String nextQueueEntry = queue.poll();
        if(nextQueueEntry == null) {
            return "No work";
        } else {
            return nextQueueEntry;
        }
    }

    // pe four
    static void printQueue(Queue<String> queue) {
        for(String element:queue) {
            System.out.println(element);
        }
    }

    // pe five
    static void processAll(Queue<String> queue) {
        while(!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}
