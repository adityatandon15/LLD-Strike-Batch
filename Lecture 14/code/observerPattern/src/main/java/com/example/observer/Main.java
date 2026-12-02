package main.java.com.example.observer;

import main.java.com.example.observer.observer.AppSubscriber;
import main.java.com.example.observer.observer.EmailSubscriber;
import main.java.com.example.observer.observer.Observer;
import main.java.com.example.observer.observer.SMSSubscriber;
import main.java.com.example.observer.observer.WhatsAppSubscriber;
import main.java.com.example.observer.subject.Product;

public class Main {
    public static void main(String[] args) {
        Product iphone = new Product("iPhone");

        Observer rahul = new EmailSubscriber("rahul@example.com");
        Observer aman = new SMSSubscriber("9876543210");
        Observer priya = new AppSubscriber("priya123");

        iphone.subscribe(rahul);
        iphone.subscribe(aman);
        iphone.subscribe(priya);

        System.out.println("--- First restock ---");
        iphone.setInStock(true);

        System.out.println("\n--- Already in stock (no notifications) ---");
        iphone.setInStock(true);

        System.out.println("\n--- Aman unsubscribes ---");
        iphone.unsubscribe(aman);
        iphone.setInStock(false);

        System.out.println("\n--- Second restock ---");
        iphone.setInStock(true);

        // Extend the system without changing the Product class.
        System.out.println("\n--- Add a new WhatsApp subscriber ---");
        Observer neha = new WhatsAppSubscriber("9123456780");
        iphone.subscribe(neha);
        iphone.setInStock(false);

        System.out.println("\n--- Third restock ---");
        iphone.setInStock(true);
    }
}
