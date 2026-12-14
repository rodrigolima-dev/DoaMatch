package io.github.rodrigolimadev.repository;

import io.github.rodrigolimadev.model.Business;
import io.github.rodrigolimadev.model.Donor;
import io.github.rodrigolimadev.model.Individual;

import java.util.ArrayList;
import java.util.List;

public class DonorRepository {
    private static final List<Donor> donors = new ArrayList<>(List.of(
            new Individual("João Silva", "joao@example.com", "12345678901"),
            new Individual("Maria Souza", "maria@example.com", "98765432100"),
            new Individual("Pedro Santos", "pedro@example.com", "45678912300"),
            new Individual("Ana Costa", "ana@example.com", "32165498700"),
            new Business("Tech Solutions", "tech@example.com", "12345678000190"),
            new Business("Mercado Central", "mercado@example.com", "98765432000110"),
            new Business("Global Services", "global@example.com", "45678912000150"),
            new Business("Empresa Alpha", "alpha@example.com", "32165498000120")
    ));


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

    public List<Donor> listDonorByType(int donorType) {
        List<Donor> filteredList = new ArrayList<>();

        if (donorType == 2) {
            for (Donor donor : donors) {
                if (donor instanceof Business) filteredList.add(donor);

            }


        } else if (donorType == 3) {
            for (Donor donor : donors) {
                if (donor instanceof Individual) filteredList.add(donor);

            }


        }


        return filteredList;
    }
}
