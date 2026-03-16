package Creational;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

// interface Payment {
//     void pay(int amount);
// }

// class UpiPayment implements Payment {
//     public void pay(int amount) {
//         System.out.println("Paid " + amount + " using UPI");
//     }
// }

// class CardPayment implements Payment {
//     public void pay(int amount) {
//         System.out.println("Paid " + amount + " using Card");
//     }
// }

// class PayPalPayment implements Payment {
//     public void pay(int amount) {
//         System.out.println("Paid " + amount + " using PayPal");
//     }
// }

// class PaymentFactory {
//     public static Payment getPayment(String type) {
//         switch (type.toLowerCase()) {
//             case "upi":
//                 return new UpiPayment();
//             case "paypal":
//                 return new PayPalPayment();
//             case "card":
//                 return new CardPayment();
//             default:
//                 throw new IllegalArgumentException("Invalid Payment Type");
//         }
//     }
// }

interface Notification {
    void send(String message);
}

class SMSNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sent " + message + " Successfully via SMS");
    }
}

class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sent " + message + " Successfully via Email");
    }
}

class SlackNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sent " + message + " Successfully via Slack");
    }
}

enum NotificationType {
    SMS, EMAIL, SLACK
}

class NotificationFactory {
    private NotificationFactory() {
    }

    private static final Map<NotificationType, Supplier<Notification>> registry = new HashMap<>();
    static {
        registry.put(NotificationType.EMAIL, EmailNotification::new);
        registry.put(NotificationType.SLACK, SlackNotification::new);
        registry.put(NotificationType.SMS, SMSNotification::new);
    }

    public static Notification getNotification(NotificationType type) {
        Supplier<Notification> notifier = registry.get(type);
        if (notifier == null) {
            throw new IllegalArgumentException("Invalid notification type");
        }
        return notifier.get();
    }

    // Optional: Add new types at runtime
    public static void register(NotificationType type, Supplier<Notification> supplier) {
        registry.put(type, supplier);
    }
}

class FactoryMain {
    public static void main(String[] args) {
        // Payment payment = PaymentFactory.getPayment("upi");
        // payment.pay(100);
        Notification notification = NotificationFactory.getNotification(NotificationType.EMAIL);
        notification.send("Welcome to design patterns practice");
    }
}