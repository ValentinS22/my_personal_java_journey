import java.util.*;

public class Main {

    public static void main(String[] args) {
        peOne();
        System.out.println("---------------");
        List<String> emails = List.of(
                "sakib@example.com", "nur@example.com", "Sakib@example.com",
                "subu@example.com", "nur@example.com", "sakib@example.com",
                "sumu@example.com");
        System.out.println(duplicateEmails(emails));
    }

    static void peOne() {
        Map<Integer, String> testMap = new HashMap<>();
        testMap.put(100, "Sakib");
        System.out.println(testMap.get(100));
    }

    // pe three
    static Map<String, Integer> duplicateEmails(List<String> emails) {
        System.out.println(emails);
        Map<String, Integer> counts = new HashMap<>();
        for(String email:emails) {
            String normalizedEmail = email.toLowerCase();
            if(counts.containsKey(normalizedEmail)) {
                int counter = counts.get(normalizedEmail) + 1;
                counts.replace(normalizedEmail, counter);
            } else {
                counts.put(email.toLowerCase(), 1);
            }
        }

        Map<String, Integer> duplicates = new HashMap<>();
        for(Map.Entry<String,Integer> count:counts.entrySet()) {
            if(count.getValue() > 1) {
                duplicates.put(count.getKey(), count.getValue());
            }
        }

        return duplicates;
    }
}
