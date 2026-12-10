package io.github.rodrigolimadev.view;

import io.github.rodrigolimadev.controllers.DonorController;
import io.github.rodrigolimadev.validations.Validations;

import javax.swing.plaf.basic.BasicScrollPaneUI;
import java.nio.file.ReadOnlyFileSystemException;
import java.util.Scanner;

public class Menu {

    public void showMenu() {
        System.out.println("""
                === Menu de doadores ===\n
                1 - Registrar Doador\n
                2 - Listar Doadores\n
                6 - Sair\n
                
                R: 
                """);
    }

    public void showDonorMenu() {

    }


    public void setChoice(int choice) {
        String name;
        String email;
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

        }
    }
}
