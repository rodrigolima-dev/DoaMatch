package io.github.rodrigolimadev.validations;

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

    public static String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("O nome não existe ou está vazio. Por favor preencha o campo.");

        }


        return name;
    }

    public static String validadeEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Preencha o campo de email, por favor");
        }

        boolean emailLimpo = email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

        if(emailLimpo) {
            return email;
        }


        throw new IllegalArgumentException("Email não existe ou é inválido.");


    }
}
