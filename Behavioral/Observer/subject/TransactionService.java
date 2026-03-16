package Behavioral.Observer.subject;

import java.util.ArrayList;
import java.util.List;

import Behavioral.Observer.event.Event;
import Behavioral.Observer.event.TransactionEvent;
import Behavioral.Observer.observer.Observer;

public class TransactionService implements Subject {

    private final List<Observer> observers = new ArrayList<>();

    // SUBJECT-SPECIFIC METHODS (PRIVATE / INTERNAL)
    private boolean checkInternational(String accountId) {
        return accountId.startsWith("INT");
    }

    private boolean isHomeBranchTransaction(String accountId) {
        return accountId.startsWith("HOME");
    }

    private String determineType(double amount) {
        return amount > 0 ? "CREDIT" : "DEBIT";
    }

    // PUBLIC BUSINESS METHOD
    public void processTransaction(String accountId, double amount) {

        boolean international = checkInternational(accountId);
        String type = determineType(amount);
        boolean homeBranch = isHomeBranchTransaction(accountId);
        TransactionEvent event = new TransactionEvent(
                accountId,
                Math.abs(amount),
                international,
                homeBranch,
                type);

        notifyObservers(event);
    }

    private void notifyObservers(Event event) {
        for (Observer o : observers) {
            o.update(event);
        }
    }

    public void registerObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }
}
