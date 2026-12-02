package main.java.com.example.observer.subject;

import main.java.com.example.observer.observer.Observer;

public interface Observable {

    void subscribe(Observer observer);

    void unsubscribe(Observer observer);

    void notifyObservers();
}
