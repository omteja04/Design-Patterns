package CreationalTask.notificationfactory;

import CreationalTask.notification.EmailNotification;
import CreationalTask.notification.Notification;

public class EmailNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}
