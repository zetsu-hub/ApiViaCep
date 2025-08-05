package com.emanuel.ApiProcurandoCep.Models;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ObterDados {
    Scanner s = new Scanner(System.in);
    private final String ENDERECO_PESQUISA = "https://viacep.com.br/ws/";
    private final String FORMATO_DE_RETORNO = "/json/";
    ConverteDados conversor = new ConverteDados();

    public void dadosPorCep () throws IOException, InterruptedException {

        System.out.println("Digite o Cep que você deseja pesquisar");
        var cep = s.nextLine();
        System.out.println("\n");


        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(ENDERECO_PESQUISA + cep + FORMATO_DE_RETORNO))
                .build();
        HttpResponse<String> response = client
                .send(request,HttpResponse.BodyHandlers.ofString());
        var retorno = response.body();

        var dados = conversor.converter(retorno, DadosCep.class);

        System.out.println(dados);
    }

    public void buscaPorEndereco() throws IOException, InterruptedException {
        System.out.println("\nDigite o estado no qual você deseja fazer a busca | Ex:(CE): ");
        var estado = s.nextLine();
        System.out.println("\nAgora digite pela cidade que você deseja fazer a busca: ");
        var cidade = s.nextLine();
        System.out.println("\nDigite o logradouro/rua pelo qual deseja buscar");
        var rua = s.nextLine();


        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(ENDERECO_PESQUISA + estado.toLowerCase() + "/"
                        + cidade.replace(" ", "+").toLowerCase()
                        + "/" + rua.replace(" ", "+").toLowerCase() + "/" + FORMATO_DE_RETORNO))
                .build();
        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());
        var resposta = response.body();

        System.out.println(resposta);
    }
}
