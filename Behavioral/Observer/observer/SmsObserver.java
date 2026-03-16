package Behavioral.Observer.observer;

import Behavioral.Observer.event.Event;
import Behavioral.Observer.event.TransactionEvent;
import Behavioral.Observer.subject.Subject;

public class SmsObserver implements Observer {

    public SmsObserver(Subject subject) {
        subject.registerObserver(this);
    }

    @Override
    public void update(Event event) {
        TransactionEvent e = (TransactionEvent) event;
        System.out.println(
                "SMS: " + e.getTransactionType() +
                        " transaction of rupees: " + e.getAmount());
    }
}
