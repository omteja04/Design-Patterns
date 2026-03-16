package CreationalTask.notificationfactory;

import CreationalTask.notification.Notification;
import CreationalTask.notification.PushNotification;

public class PushNotificationFactory  extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new PushNotification();
    }
    
}
