package io.github.rodrigolimadev.view;

import io.github.rodrigolimadev.controllers.DonorController;
import io.github.rodrigolimadev.repository.DonorRepository;
import io.github.rodrigolimadev.validations.Validations;

import java.util.Scanner;

public class Menu {
    DonorRepository repo = new DonorRepository();

    public void showMenu() {
        System.out.println("""
                === Menu de doadores ===\n
                1 - Registrar Doador\n
                2 - Listar Doadores\n
                3 - Listar doações
                6 - Sair\n
                
                R: 
                """);
    }

    public void showDonorMenu() {

    }


    public void setChoice(int choice) {
        String name;
        String email;

        int option;
        int type;
        String document;

        Scanner input = new Scanner(System.in);

        switch (choice) {
            case 1:
                System.out.println("Nome: ");
                name = input.nextLine();

                System.out.println("\nEmail: ");
                email = Validations.validadeEmail(input.nextLine());

                System.out.println("\nTipo (1 - empresa | 2 - individual: ");
                type = input.nextInt();
                input.nextLine();

                if(type == 1) {
                    System.out.println("\nCNPJ: ");
                    document = Validations.validateCNPJ(input.nextLine());

                    DonorController.register(
                            name,
                            email,
                            type,
                            document
                    );

                } else if (type == 2) {
                    System.out.println("\nCPF: ");
                    document = Validations.validateCPF(input.nextLine());

                    DonorController.register(
                            name,
                            email,
                            type,
                            document
                    );
                } else System.out.println("Digite uma opção válida.");

                break;

            case 2:
                System.out.println("\nListar:\n1 - Tudo\n2 - Empresarial\n3 - Individual\nR: ");
                option = input.nextInt();

                switch (option) {
                    case 1:
                        if (repo.getDonors().isEmpty()) {
                            System.out.println("Nenhum doador cadastrado.");
                            return;
                        }

                        System.out.println(repo.getDonors());
                        break;

                    case 2:
                        if (repo.listDonorByType(2).isEmpty()) {
                            System.out.println("Nenhum doador cadastrado.");
                            return;
                        }

                        System.out.println(repo.listDonorByType(2));
                        break;


                    case 3:
                        if (repo.listDonorByType(3).isEmpty()) {
                            System.out.println("Nenhum doador cadastrado.");
                            return;
                        }

                        System.out.println(repo.listDonorByType(3));
                        break;


                    default:
                        System.out.println("Digite uma opção válida.");
                        break;
                }
                break;


            case 3:




        }
    }
}
