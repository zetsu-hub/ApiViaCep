package com.emanuel.ApiProcurandoCep.Menu;

import com.emanuel.ApiProcurandoCep.Interface.Cep;
import com.emanuel.ApiProcurandoCep.Interface.DadosCep;
import com.emanuel.ApiProcurandoCep.Interface.DadosEndereco;
import com.emanuel.ApiProcurandoCep.Interface.Enderecos;
import com.emanuel.ApiProcurandoCep.Models.ConsumoApi;
import com.emanuel.ApiProcurandoCep.Models.ConverteDados;
import com.emanuel.ApiProcurandoCep.Models.ObterDados;
import com.emanuel.ApiProcurandoCep.Repository.CepRepository;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class Menu extends ObterDados {
    Scanner s = new Scanner(System.in);
    private static final String ENDERECO_PESQUISA = "https://viacep.com.br/ws/";
    private static final String FORMATO_DE_RETORNO = "/json/";
    static ConverteDados conversor = new ConverteDados();
    static ConsumoApi consumo = new ConsumoApi();
    private List<Cep>ceps = new ArrayList<>();

    private CepRepository repositorio;

    public Menu(CepRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void menu() throws IOException, InterruptedException {
        var escolhaDasOpcoes = -1;
        Scanner leitor;
        while (escolhaDasOpcoes != 0) {
             leitor = new Scanner(System.in);

             String principal = """
                    
                    1. Cep
                    2. Endereço
                    3. Listar endereços pesquisados anteriormente
                    
                    0. Sair
                    
                    ------------------------------------------
                    Digite a forma de pesquisa desejada: 
                    
                    """;

             System.out.println(principal);
             escolhaDasOpcoes = leitor.nextInt();
             leitor.nextLine();
             System.out.println("\n");

             switch (escolhaDasOpcoes) {
                case 1:
                    buscarCep();
                    break;
                case 2:
                    buscaPorEndereco();
                    break;
                case 3:

                    listarEnderecos();
                    break;
                case 0:
                    System.out.println("Finalizando programa...");
                    break;
                default:
                    System.out.println("Opção inválida... Escolha uma outra opção");
             }
        }
    }



    private void buscarCep() throws IOException, InterruptedException {
        DadosCep dados = dadosPorCep();
        Cep cep = new Cep(dados);

        repositorio.save(cep);
        System.out.println(dados);
    }

    private DadosCep dadosPorCep () throws IOException, InterruptedException {

        System.out.println("Digite o Cep que você deseja pesquisar");
        var cep = s.nextLine();
        System.out.println("\n");
        var chamadaCep = consumo.obterDados(ENDERECO_PESQUISA + cep.replace(" ", "%20") + FORMATO_DE_RETORNO);

        var novaChamada = conversor.converter(chamadaCep, DadosCep.class);

        return novaChamada;

    }

    private void buscaPorEndereco() throws IOException, InterruptedException {

        System.out.println("\nDigite o estado no qual você deseja fazer a busca | Ex:(CE): ");
        var estado = s.nextLine();
        System.out.println("\nAgora digite pela cidade que você deseja fazer a busca: ");
        var cidade = s.nextLine();
        System.out.println("\nDigite o logradouro/rua pelo qual deseja buscar");
        var rua = s.nextLine();

        var enderecos = consumo.obterDados(ENDERECO_PESQUISA + "/" + estado.toUpperCase().replace
                (" ", "%20") + "/" + cidade.replace(" ", "%20") + "/" +
                rua.replace(" ", "%20") + FORMATO_DE_RETORNO );

        var json = obterLista(enderecos, Enderecos.class);

        json.forEach(e -> System.out.println(
                        "\nCep: " + e.getCep() +
                        "\nLogradouro: " + e.getLogradouro() + "(" + e.getUf() + ")" +
                        "\nComplemento: " + e.getComplemento() +
                        "\nUnidade: " + e.getUnidade() +
                        "\nBarrio: " + e.getBairro() + " - " + e.getLocalidade() +
                        "\nEstado: " + e.getEstado() +
                        "\nRegião: " + e.getRegiao()));


        System.out.println("\nDigite o cep desejado: ");
        String escolha = s.nextLine();

        List<Enderecos> resultado = json.stream()
                .filter(e -> e.getCep().contains(escolha))
                .collect(Collectors.toList());
        resultado.forEach(System.out::println);

    }




    private void listarEnderecos(){

        ceps = repositorio.findAll();
        System.out.println("--- Histórico de Ceps ---");
        ceps.stream()
                .sorted(Comparator.comparing(Cep::getDdd).reversed())
                .forEach(System.out::println);
    }







}
