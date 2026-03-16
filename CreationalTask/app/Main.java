package CreationalTask.app;

import CreationalTask.notificationfactory.EmailNotificationFactory;
import CreationalTask.notificationfactory.NotificationFactory;
import CreationalTask.notificationfactory.SMSNotificationFactory;
import CreationalTask.providerfactory.DefaultProviderFactory;
import CreationalTask.providerfactory.AlternateProviderFactory;
import CreationalTask.providerfactory.ProviderFactory;
import CreationalTask.service.NotificationService;

public class Main {
    public static void main(String[] args) {
        NotificationFactory notificationFactory = new EmailNotificationFactory();
        ProviderFactory providerFactory = new DefaultProviderFactory();
        NotificationService notificationService = new NotificationService(notificationFactory, providerFactory);
        notificationService.send("Hello World!");

        notificationFactory = new SMSNotificationFactory();
        providerFactory = new AlternateProviderFactory();
        notificationService = new NotificationService(notificationFactory, providerFactory);
        notificationService.send("Hello World!");
    }
}
