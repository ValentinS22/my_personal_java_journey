import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        peOne();
        peTwo();
    }

    static void peOne() {
        Map<String, String> countryNames = new HashMap<>();
        countryNames.put("BD", "Bangladesh");
        countryNames.put("EE", "Estonia");
        countryNames.put("FI", "Finnland");

        System.out.println(countryNames.get("EE"));
        System.out.println("Does SE exist? " + countryNames.containsKey("SE"));
        System.out.println("NW does not exist and should show unknown --> " + countryNames.getOrDefault("NW", "Unknown"));
        countryNames.remove("FI");
        System.out.println("Final map size: " + countryNames.size());
    }

    static void peTwo() {
        Map<String, Integer> tagCount = new HashMap<>();
        tagCount.put("java" , 3);
        tagCount.put("backend", 2);
        tagCount.put("spring", 1);
        System.out.println(tagCount);
    }

    static void peTrhee() {

    }
}
