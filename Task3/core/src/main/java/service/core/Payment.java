package service.core;

import java.time.LocalDate;

public class Payment {

    private String username;
    private String reference;
    private String title;
    private LocalDate datePurchased;
    private double price;

    public Payment(String username, String reference, String title, LocalDate datePurchased, double price) {
        setUsername(username);
        setReference(reference);
        setTitle(title);
        setDatePurchased(datePurchased);
        setPrice(price);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        if (reference == null || reference.trim().isEmpty()) {
            throw new IllegalArgumentException("Reference cannot be empty");
        }
        this.reference = reference;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
    }

    public LocalDate getDatePurchased() {
        return datePurchased;
    }

    public void setDatePurchased(LocalDate datePurchased) {
        if (datePurchased == null) {
            throw new IllegalArgumentException("Date purchased cannot be null");
        }
        this.datePurchased = datePurchased;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }
}
