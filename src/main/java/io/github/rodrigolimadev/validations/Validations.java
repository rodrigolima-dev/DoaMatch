package io.github.rodrigolimadev.controllers;

public class Validations {

    public static String validateCPF(String cpf) {
            if (cpf == null) {
                throw new IllegalArgumentException("CPF não pode ser nulo");
            }

            String cpfLimpo = cpf.replaceAll("\\D", "");

            if (cpfLimpo.length() != 11) {
                throw new IllegalArgumentException("CPF deve conter 11 dígitos numéricos");
            }

            return cpfLimpo;
        }


    public static String validateCNPJ(String cnpj) {
        if (cnpj == null) throw new IllegalArgumentException("CNPJ nulo");

        String cnpjLimpo = cnpj.replaceAll("[^a-zA-Z0-9]", ""); // ou "\\D" se for só números

        if (cnpjLimpo.length() != 14) {
            throw new IllegalArgumentException("CNPJ deve ter 14 caracteres");
        }


        return cnpjLimpo;
    }
}
