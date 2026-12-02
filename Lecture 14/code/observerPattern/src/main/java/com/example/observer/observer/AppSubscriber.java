package main.java.com.example.observer.observer;

import main.java.com.example.observer.subject.Product;

public class AppSubscriber implements Observer {
    private final String username;

    public AppSubscriber(String username) {
        this.username = username;
    }

    @Override
    public void update(Product product) {
        System.out.println("App notification sent to " + username + ": "
                + product.getName() + " is back in stock!");
    }
}
