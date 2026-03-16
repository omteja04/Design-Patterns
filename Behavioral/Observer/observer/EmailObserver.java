package Behavioral.Observer.observer;

import Behavioral.Observer.event.Event;
import Behavioral.Observer.event.TransactionEvent;
import Behavioral.Observer.subject.Subject;

public class EmailObserver implements Observer {

    public EmailObserver(Subject subject) {
        subject.registerObserver(this);
    }

    @Override
    public void update(Event event) {
        TransactionEvent e = (TransactionEvent) event;
        System.out.println(
                "Email: " + e.getTransactionType() +
                        " transaction of rupees: " + e.getAmount());
    }
}
