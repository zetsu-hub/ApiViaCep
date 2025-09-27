package com.emanuel.ApiProcurandoCep.Interface;

import jakarta.persistence.*;

@Entity
@Table(name = "Ceps")
public class Cep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(mappedBy = "cep")
    private String cep;
    private String rua;
    private String complemento;
    private String uf;
    private String estado;
    private int ddd;
    private String regiao;
    private String localidade;
    private String bairro;

    public Cep(){}


    public Cep(DadosCep dadosCep) {
        this.rua = dadosCep.cep();
        this.rua = dadosCep.rua();
        this.complemento = dadosCep.complemento();
        this.uf = dadosCep.uf();
        this.estado = dadosCep.estado();
        this.ddd = dadosCep.ddd();
        this.regiao = dadosCep.regiao();
        this.localidade = dadosCep.localidade();
        this.bairro = dadosCep.bairro();
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getDdd() {
        return ddd;
    }

    public void setDdd(int ddd) {
        this.ddd = ddd;
    }

    public String getRegiao() {
        return regiao;
    }

    public void setRegiao(String regiao) {
        this.regiao = regiao;
    }

    public String getLocalidade() {
        return localidade;
    }

    public void setLocalidade(String localidade) {
        this.localidade = localidade;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    @Override
    public String toString() {
        return  "\nCep: " + cep +
                "\nRua: " + rua +
                "\nBairro: " + bairro +
                "\nComplemento: " + complemento +
                "\nEstado (ddd): " + estado + "(" + ddd +")" + " - " + uf +
                "\nRegião: " + regiao +
                "\nLocalidade: " + localidade;

    }
}





