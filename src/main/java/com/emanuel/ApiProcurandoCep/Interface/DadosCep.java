package com.emanuel.ApiProcurandoCep.Interface;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosCep(@JsonAlias("logradouro") String rua,
                       @JsonAlias("complemento") String complemento,
                       @JsonAlias("uf") String uf,
                       @JsonAlias("estado") String estado,
                       @JsonAlias("ddd") int ddd,
                       @JsonAlias("regiao") String regiao,
                       @JsonAlias("localidade") String localidade,
                       @JsonAlias("bairro") String bairro) {

    @Override
    public String toString() {
        return "Dados do cep indicado: " +
                "\nRua: " + rua +
                "\nComplemento: " + complemento +
                "\nEstado: " + estado + " ("+ uf +")" +
                "\nLocalidade: " + localidade +
                "\nBairro: " + bairro +
                "\nDDD: " + ddd +
                "\nRegião: " + regiao;
    }
}
