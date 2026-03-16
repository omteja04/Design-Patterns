package Behavioral.Observer.client;

import Behavioral.Observer.observer.AuditObserver;
import Behavioral.Observer.subject.TransactionService;

public class ObserverClient {
    public static void main(String[] args) {
        TransactionService service = new TransactionService();
        // new SmsObserver(service);
        // new EmailObserver(service);
        // new FraudObserver(service);
        new AuditObserver(service);
        service.processTransaction("HOME-ACC123", -250.75);
        System.out.println();
        // service.processTransaction("ACC123", 12350.75, "Credit Card");
    }
}
