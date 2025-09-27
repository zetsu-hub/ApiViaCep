package com.emanuel.ApiProcurandoCep.Interface;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosEndereco(@JsonAlias("cep") String cep,
                            @JsonAlias("logradouro") String logradouro,
                            @JsonAlias("complemento") String complemento,
                            @JsonAlias("unidade") String unidade,
                            @JsonAlias("bairro") String bairro,
                            @JsonAlias("localidade") String localidade,
                            @JsonAlias("uf") String uf,
                            @JsonAlias("Estado") String estado ,
                            @JsonAlias("regiao") String regiao,
                            @JsonAlias("ddd") Integer ddd){
}
