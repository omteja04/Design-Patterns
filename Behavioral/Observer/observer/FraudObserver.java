package Behavioral.Observer.observer;

import Behavioral.Observer.event.Event;
import Behavioral.Observer.event.TransactionEvent;
import Behavioral.Observer.subject.Subject;

public class FraudObserver implements Observer {

    public FraudObserver(Subject subject) {
        subject.registerObserver(this);
    }

    @Override
    public void update(Event event) {
        TransactionEvent e = (TransactionEvent) event;

        if (e.isInternational() && e.getAmount() > 100000) {
            System.out.println("FRAUD ALERT: High-risk international transaction!");
        }
    }
}
