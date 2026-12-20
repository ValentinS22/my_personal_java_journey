import java.util.*;

public class RouteMap {

    Map<String, List<String>> roads = new HashMap<>();


    public void addRoad(String first, String second) {
        if (first == null || second == null || first.isBlank() || second.isBlank() || first.equals(second)) {
            throw new IllegalArgumentException("A road needs two different areas.");
        }
        connect(first, second);
        connect(second, first);
    }

    private void connect(String from, String to) {
        if (!roads.containsKey(from)) {
            roads.put(from, new ArrayList<>());
        }
        roads.get(from).add(to);
    }

    public int hops(String from, String to) {
        if (!roads.containsKey(from) || !roads.containsKey(to)) {
            return -1;
        }

        Map<String, Integer> distance = new HashMap<>();
        Queue<String> queue = new ArrayDeque<>();
        distance.put(from, 0);
        queue.offer(from);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(to)) {
                return distance.get(current);
            }

            for (String neighbor : roads.get(current)) {
                if (!distance.containsKey(neighbor)) {
                    distance.put(neighbor, distance.get(current) + 1);
                    queue.offer(neighbor);
                }
            }
        }

        return -1;
    }
}
