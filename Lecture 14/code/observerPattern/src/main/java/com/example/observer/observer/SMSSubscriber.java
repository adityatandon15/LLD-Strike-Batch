package main.java.com.example.observer.observer;

import main.java.com.example.observer.subject.Product;

public class SMSSubscriber implements Observer {
    private final String phone;

    public SMSSubscriber(String phone) {
        this.phone = phone;
    }

    @Override
    public void update(Product product) {
        System.out.println("SMS sent to " + phone + ": "
                + product.getName() + " is back in stock!");
    }
}
