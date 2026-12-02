package main.java.com.example.observer.observer;

import main.java.com.example.observer.subject.Product;

// A new observer can be added without modifying Product.
public class WhatsAppSubscriber implements Observer {
    private final String phone;

    public WhatsAppSubscriber(String phone) {
        this.phone = phone;
    }

    @Override
    public void update(Product product) {
        System.out.println("WhatsApp notification sent to " + phone + ": "
                + product.getName() + " is back in stock!");
    }
}
