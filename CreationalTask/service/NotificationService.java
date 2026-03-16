package CreationalTask.service;

import CreationalTask.logger.Logger;
import CreationalTask.notification.EmailNotification;
import CreationalTask.notification.Notification;
import CreationalTask.notification.PushNotification;
import CreationalTask.notification.SMSNotification;
import CreationalTask.notificationfactory.NotificationFactory;
import CreationalTask.payload.PushPayLoad;
import CreationalTask.provider.email.EmailProvider;
import CreationalTask.provider.push.PushProvider;
import CreationalTask.provider.sms.SMSProvider;
import CreationalTask.providerfactory.ProviderFactory;

public class NotificationService {
    private final NotificationFactory notificationFactory;
    private final ProviderFactory providerFactory;
    private final Logger logger;

    public NotificationService(NotificationFactory notificationFactory,
            ProviderFactory providerFactory) {
        this.notificationFactory = notificationFactory;
        this.providerFactory = providerFactory;
        this.logger = Logger.getInstance();
    }

    public void send(String message) {
        logger.log("Notification request received");
        Notification notification = notificationFactory.createNotification();
        if (notification instanceof EmailNotification) {
            EmailProvider emailProvider = providerFactory.createEmailProvider();
            emailProvider.sendEmail(message);
            logger.log("Email notification sent");
        } else if (notification instanceof SMSNotification) {
            SMSProvider smsProvider = providerFactory.createSMSProvider();
            smsProvider.sendSMS(message);
            logger.log("SMS notification sent");
        } else if (notification instanceof PushNotification) {
            PushPayLoad payload = new PushPayLoad.Builder().setTitle("Alert").setBody(message).setPriority("HIGH")
                    .build();
            PushProvider pushProvider = providerFactory.createPushProvider();
            pushProvider.sendPush(payload);
            logger.log("Push notification sent");
        }
    }
}
