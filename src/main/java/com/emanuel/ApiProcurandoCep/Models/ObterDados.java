package com.emanuel.ApiProcurandoCep.Models;

import com.emanuel.ApiProcurandoCep.Interface.DadosCep;
import com.emanuel.ApiProcurandoCep.Interface.DadosEndereco;

import java.io.IOException;
import java.util.Scanner;

public class ObterDados extends ConsumoApi {
    Scanner s = new Scanner(System.in);
    private final String ENDERECO_PESQUISA = "https://viacep.com.br/ws/";
    private final String FORMATO_DE_RETORNO = "/json/";
    ConverteDados conversor = new ConverteDados();
    ConsumoApi consumo = new ConsumoApi();

    public void dadosPorCep () throws IOException, InterruptedException {

        System.out.println("Digite o Cep que você deseja pesquisar");
        var cep = s.nextLine();
        System.out.println("\n");

       var chamadaCep = consumo.
               obterDados(ENDERECO_PESQUISA + cep.replace(" ", "%20") + FORMATO_DE_RETORNO);

       var novaChamada = conversor.converter(chamadaCep, DadosCep.class);
       System.out.println(novaChamada);
    }

    public void buscaPorEndereco() throws IOException, InterruptedException {

        System.out.println("\nDigite o estado no qual você deseja fazer a busca | Ex:(CE): ");
        var estado = s.nextLine();
        System.out.println("\nAgora digite pela cidade que você deseja fazer a busca: ");
        var cidade = s.nextLine();
        System.out.println("\nDigite o logradouro/rua pelo qual deseja buscar");
        var rua = s.nextLine();

        for (int i = 0; i < 10; i++) {
            var chamadaEndereco = consumo
                    .obterDados(ENDERECO_PESQUISA + "/" + estado + "/" +
                            cidade.replace(" ", "%20").toUpperCase()
                            + "/" + rua.replace("", "%20").toUpperCase()
                            + FORMATO_DE_RETORNO);

            var chamadaConvertida = conversor.converter(chamadaEndereco, DadosEndereco.class);
            System.out.println(chamadaConvertida);
        }
    }
}
