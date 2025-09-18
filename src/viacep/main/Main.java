package viacep.main;

import viacep.model.Adress;
import viacep.model.FileGenerator;
import viacep.model.SearchCep;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SearchCep search = new SearchCep();

        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite seu CEP: ");
        String cep = leitura.nextLine();

        try {
            Adress adress = search.searchAdress(cep);
            System.out.println(adress);
            FileGenerator generator = new FileGenerator();
            generator.saveJson(adress);
        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando a aplicação");
        }
    }
}