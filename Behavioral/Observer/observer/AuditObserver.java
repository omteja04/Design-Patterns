package Behavioral.Observer.observer;

import Behavioral.Observer.event.Event;
import Behavioral.Observer.event.TransactionEvent;
import Behavioral.Observer.subject.Subject;

public class AuditObserver implements Observer {

    public AuditObserver(Subject subject) {
        subject.registerObserver(this);
    }

    @Override
    public void update(Event event) {
        TransactionEvent e = (TransactionEvent) event;
        System.out.println("Audit Log - Transaction Details: ");
        System.out.println("Account ID: " + e.getAccountId());
        System.out.println("Transaction Type: " + e.getTransactionType());
        System.out.println("Amount: " + e.getAmount());
        System.out.println(e.isInternational() ? "International Transaction" : "Domestic Transaction");
        System.out.println(e.isHomeBranch() ? "Home Branch Transaction" : "Non-Home Branch Transaction");
    }

}