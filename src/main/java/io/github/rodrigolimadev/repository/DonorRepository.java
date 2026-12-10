package io.github.rodrigolimadev.repository;

import io.github.rodrigolimadev.model.Donor;

import java.util.ArrayList;
import java.util.List;

public class DonorRepository {
    private static final List<Donor> donors = new ArrayList<>();


    public List<Donor> getDonors() {
        return donors;
    }

    public void addDonor(Donor donor) {
        donors.add(donor);
    }

    public boolean donorExists(String document) {
        for (Donor d : donors) {
            if (d.getDocument().equals(document)) {
                return true;
            }
        }

        return false;
    }
}
