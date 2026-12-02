package main.java.com.example.observer.subject;

import main.java.com.example.observer.observer.Observer;
import java.util.ArrayList;
import java.util.List;

public class Product implements Observable {
    private final String name;
    private boolean inStock;
    private final List<Observer> observers = new ArrayList<>();

    public Product(String name) {
        this.name = name;
        this.inStock = false;
    }

    @Override
    public void subscribe(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }

    public void setInStock(boolean inStock) {
        boolean wasInStock = this.inStock;
        this.inStock = inStock;

        // Notify only when the product becomes available again.
        if (!wasInStock && inStock) {
            notifyObservers();
        }
    }

    public String getName() {
        return name;
    }

    public boolean isInStock() {
        return inStock;
    }
}
