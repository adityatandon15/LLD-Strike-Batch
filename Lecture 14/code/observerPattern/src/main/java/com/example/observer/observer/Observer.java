package main.java.com.example.observer.observer;

import main.java.com.example.observer.subject.Product;

public interface Observer {
    void update(Product product);
}
