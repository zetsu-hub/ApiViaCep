package com.emanuel.ApiProcurandoCep.Interface;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosEndereco(@JsonAlias("cep") String cep,@JsonAlias("logradouro") String rua,
                           @JsonAlias("complemento") String complemento,
                            @JsonAlias("uf") String uf, @JsonAlias("bairro") String bairro,
                            @JsonAlias("estado") String estado, @JsonAlias("regiao") String regiao,
                            @JsonAlias("ddd")String ddd, @JsonAlias("unidade") String unidade) {

    @Override
    public String toString() {
        return "\nLogradouro: " + rua + " (" + uf + ")" +" | " + unidade + " | " + complemento +
                "\nBairro: " + bairro +
                "\n Região: " + regiao + " (" + ddd + ")";
    }
}
