package com.emanuel.ApiProcurandoCep.Models;

import java.io.IOException;
import java.util.Scanner;

public class Menu extends ObterDados {
    public static void menu() throws IOException, InterruptedException {
        ObterDados escolha = new ObterDados();

        Scanner leitor = new Scanner(System.in);

        System.out.println("Como você desejará pesquisar o endereço: \n ");

        System.out.println("1. Por CEP");
        System.out.println("2. Por Rua/Estado");
        System.out.println("3. Sair");

        System.out.println("\nEscolha uma das opções acima: ");
        var escolhaDasOpcoes = leitor.nextInt();
        leitor.nextLine();
        System.out.println("\n");

        switch (escolhaDasOpcoes){
            case 1:
                escolha.dadosPorCep();
                break;
            case 2:
                escolha.buscaPorEndereco();
                break;
            case 3:
                System.out.println("Muito obrigado por usar nosso progama! Esperamos ver você por aqui novamente :)");
                break;
            default:
                System.out.println("Opção inválida... Escolha uma outra opção");
        }


    }
}
