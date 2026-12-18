package notification;

public final class FailingNotificationSender implements NotificationSender {

    @Override
    public boolean send(String recipient, String message) {
        return false;
    }
}
