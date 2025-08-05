package com.emanuel.ApiProcurandoCep.Models;

import java.io.IOException;
import java.util.Scanner;

public class Menu extends ObterDados {
    public void menu() throws IOException, InterruptedException {
        ObterDados escolha = new ObterDados();

        Scanner leitor = new Scanner(System.in);

        System.out.println("Como você desejará pesquisar o endereço: \n ");

        System.out.println("1. Por CEP");
        System.out.println("2. Por Rua/Estado");
        System.out.println("3. Sair");

        System.out.println("\nEscolha uma das opções acima: ");
        var escolhaDasOpcoes = leitor.nextLine();
        System.out.println("\n");

        if (escolhaDasOpcoes.equals("1")){
            escolha.dadosPorCep();
        } else if (escolhaDasOpcoes.equals("2")) {
            escolha.buscaPorEndereco();
        }


    }
}
