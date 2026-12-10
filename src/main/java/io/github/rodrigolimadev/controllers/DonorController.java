// Register, aqui ficam os métodos de verificação e criação

package io.github.rodrigolimadev.controllers;

import io.github.rodrigolimadev.model.Business;
import io.github.rodrigolimadev.model.Donor;
import io.github.rodrigolimadev.model.Individual;
import io.github.rodrigolimadev.repository.DonorRepository;

import java.util.ArrayList;
import java.util.List;

public class DonorController {
    private static final DonorRepository repository = new DonorRepository();

    public static void register (String name, String email, int type, String document) {


        // what type
        if (type == 1) {

            if(repository.donorExists(document)) {
                System.out.println("Usuário já existe.");
                return;
            }

            repository.addDonor(new Business(name, email, document));
            System.out.println("\nUsuário cadastrado com sucesso.\n" + repository.getDonors().getLast());

        }

        else if (type == 2 ){
            if(repository.donorExists(document)) {
                System.out.println("Usuário já existe.");
                return;
            }

            repository.addDonor(new Individual(name, email, document));
            System.out.println("\nUsuário cadastrado com sucesso.\n" + repository.getDonors().getLast());
        }

        else System.out.println("Digite uma opção valida.");


        // verify if exists


    }
}
