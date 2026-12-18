package notification;

public interface NotificationSender {

    boolean send(String recipient, String message);
}