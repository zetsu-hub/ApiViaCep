package com.emanuel.ApiProcurandoCep.Models;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ObterDados {
    private final String ENDERECO_PESQUISA = "https://viacep.com.br/ws/";
    ConverteDados conversor = new ConverteDados();

    public void dadosPorCep () throws IOException, InterruptedException {
        Scanner s = new Scanner(System.in);
        System.out.println("Digite o Cep que você deseja pesquisar");
        var cep = s.nextLine();


        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(ENDERECO_PESQUISA + cep +"/json/"))
                .build();
        HttpResponse<String> response = client
                .send(request,HttpResponse.BodyHandlers.ofString());
        var retorno = response.body();

        var dados = conversor.converter(retorno, DadosCep.class);

        System.out.println(dados);


    }
}
