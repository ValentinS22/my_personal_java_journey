import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        RouteMap map = new RouteMap();
        map.addRoad("Depot", "Gulshan");
        map.addRoad("Depot", "Tejgaon");
        map.addRoad("Gulshan", "Banani");
        map.addRoad("Tejgaon", "Dhanmondi");
        map.addRoad("Banani", "Uttara");
        map.addRoad("Banani", "Mirpur");
        map.addRoad("Dhanmondi", "Mirpur");

        System.out.println("Depot -> Mirpur: " + map.hops("Depot", "Mirpur") + " hops");
        System.out.println("Depot -> Depot: " + map.hops("Depot", "Depot") + " hops");
        System.out.println("Depot -> Motijheel: " + map.hops("Depot", "Motijheel"));

        List<Delivery> deliveries = new ArrayList<>();
        deliveries.add(new Delivery("Sakib", "Banani", 5200));
        deliveries.add(new Delivery("Nur", "Gulshan", 3100));
        deliveries.add(new Delivery("Subu", "Mirpur", 9800));
        deliveries.add(new Delivery("Sumu", "Dhanmondi", 5200));
        deliveries.add(new Delivery("Jalisa", "Uttara", 12500));
        deliveries.add(new Delivery("Samiul", "Tejgaon", 2400));

        System.out.println("Route order:");
        for (Delivery delivery : DeliveryPlanner.sortByDistance(deliveries)) {
            int hops = map.hops("Depot", delivery.getArea());
            System.out.println("  " + delivery + ", hops: " + hops);
        }
        System.out.println("First added is still: " + deliveries.get(0));
        System.out.println("Nearest 3: " + DeliveryPlanner.nearest(deliveries, 3));

        int[] servedPostcodes = {1000, 1205, 1208, 1212, 1213, 1216, 1230};
        System.out.println("1230 served: " + DeliveryPlanner.isServed(servedPostcodes, 1230));
        System.out.println("1000 served: " + DeliveryPlanner.isServed(servedPostcodes, 1000));
        System.out.println("1207 served: " + DeliveryPlanner.isServed(servedPostcodes, 1207));
    }
}
