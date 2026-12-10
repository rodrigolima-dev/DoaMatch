package io.github.rodrigolimadev.model;

import io.github.rodrigolimadev.validations.Validations;

public class Individual extends Donor {
    String cpf;

    public Individual(String name, String email, String cpf) {
        super(name, email);
        this.cpf = cpf;

    }


    @Override
    public String getDocument() {
        return cpf;
    }

    @Override
    public String toString() {
        return super.toString() + "\nCPF: " + cpf;
    }
}
