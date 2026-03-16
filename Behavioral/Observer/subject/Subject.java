package Behavioral.Observer.subject;

import Behavioral.Observer.observer.Observer;

public interface Subject {
    void registerObserver(Observer o);

    void removeObserver(Observer o);
}
