import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class DeliveryPlanner {

    static final Comparator<Delivery> NEAREST_FIRST =
            Comparator.comparingInt(Delivery::getDistanceInMeters)
                    .thenComparing(Delivery::getRecipient);

    static List<Delivery> sortByDistance(List<Delivery> deliveries) {
        List<Delivery> sorted = new ArrayList<>(deliveries);
        sorted.sort(NEAREST_FIRST);
        return sorted;
    }

    static List<Delivery> nearest(List<Delivery> deliveries, int k) {
        if (k <= 0) {
            throw new IllegalArgumentException("k must be positive.");
        }

        PriorityQueue<Delivery> heap = new PriorityQueue<>(NEAREST_FIRST.reversed());
        for (Delivery delivery : deliveries) {
            heap.offer(delivery);
            if (heap.size() > k) {
                heap.poll();
            }
        }

        List<Delivery> result = new ArrayList<>();
        while (!heap.isEmpty()) {
            result.add(0, heap.poll());
        }
        return result;
    }

    static boolean isServed(int[] sortedPostcodes, int postcode) {
        int left = 0;
        int right = sortedPostcodes.length - 1;

        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (sortedPostcodes[middle] == postcode) {
                return true;
            }
            if (sortedPostcodes[middle] < postcode) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return false;
    }
}