package CreationalTask.notificationfactory;

import CreationalTask.notification.Notification;
import CreationalTask.notification.SMSNotification;

public class SMSNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new SMSNotification();
    }
}
