package io.github.rodrigolimadev.model;

public class Donation {
    private String item;
    private int quantity;
    private Donor donor;

    public Donation(String item, int quantity, Donor donor) {
        this.item = item;
        this.quantity = quantity;
        this.donor = donor;
    }


}
