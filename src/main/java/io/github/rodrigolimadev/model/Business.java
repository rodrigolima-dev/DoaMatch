package io.github.rodrigolimadev.model;

import io.github.rodrigolimadev.validations.Validations;

public class Business extends Donor {
    private final String cnpj;

    public Business(String name, String email, String cnpj) {
        super(name, email);
        this.cnpj = cnpj;
    }


    @Override
    public String getDocument() {
        return cnpj;
    }

    @Override
    public String toString() {
        return super.toString() + "\nCNPJ: " + cnpj;
    }
}
