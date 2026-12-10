package io.github.rodrigolimadev;

import io.github.rodrigolimadev.model.Business;
import io.github.rodrigolimadev.model.Donor;
import io.github.rodrigolimadev.model.Individual;
import io.github.rodrigolimadev.view.Menu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        Scanner input = new Scanner(System.in);

        int choice = 0;


        do {
            menu.showMenu();
            choice = input.nextInt();

            if(choice < 0 || choice > 6) System.out.println("Selecione uma opção válida.");
            else menu.setChoice(choice);


        } while (choice != 6);
    }
}