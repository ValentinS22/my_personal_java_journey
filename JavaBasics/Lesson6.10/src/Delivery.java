public class Delivery {
    private final String recipient;
    private final String area;
    private final int distanceInMeters;

    Delivery(String recipient, String area, int distanceInMeters) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient is required.");
        }
        if (area == null || area.isBlank()) {
            throw new IllegalArgumentException("Area is required.");
        }
        if (distanceInMeters < 0) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }

        this.recipient = recipient;
        this.area = area;
        this.distanceInMeters = distanceInMeters;
    }

    String getRecipient() {
        return recipient;
    }

    String getArea() {
        return area;
    }

    int getDistanceInMeters() {
        return distanceInMeters;
    }

    @Override
    public String toString() {
        return recipient + " (" + area + ", " + distanceInMeters + " m)";
    }
}
