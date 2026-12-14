package io.github.rodrigolimadev.model;
import java.util.List;
import java.util.UUID;

public abstract class Donor {
    private final String id;
    private String name;
    private String email;

    private List<Donation> donations;

    public Donor(String name, String email) {
        // generating a random id for the new donors.
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //abstract method to force subclasses to implement it and for the parent class to have access to the respective attribute
    public abstract String getDocument();


    @Override
    public String toString() {
        return "ID: " + id + "\nNome: " + name +"\nEmail: " + email;
    }
}
