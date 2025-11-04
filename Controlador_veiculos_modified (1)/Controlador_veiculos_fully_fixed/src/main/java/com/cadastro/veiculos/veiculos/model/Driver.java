package com.cadastro.veiculos.veiculos.model;

public class Driver {
    private String id;
    private String nome;
    private String endereco;
    private String cnh;
    private String setor;

    public Driver() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public String getCnh() { return cnh; }
    public void setCnh(String cnh) { this.cnh = cnh; }
    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }
}
