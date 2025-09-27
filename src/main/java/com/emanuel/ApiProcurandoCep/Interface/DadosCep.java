package com.emanuel.ApiProcurandoCep.Interface;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosCep(@JsonAlias("Cep") String cep,
                       @JsonAlias("logradouro") String rua,
                       @JsonAlias("complemento") String complemento,
                       @JsonAlias("uf") String uf,
                       @JsonAlias("estado") String estado,
                       @JsonAlias("ddd") int ddd,
                       @JsonAlias("regiao") String regiao,
                       @JsonAlias("localidade") String localidade,
                       @JsonAlias("bairro") String bairro) {
}
