package com.mycompany.projetomuseu.modelo.entidade;

public class Curador {
    private Integer codCurador;
    private String nomeCurador;
    private String cpf;
    private Double salario;
    private String titulacao;
    private String formacao;
    private String telefone;
    private String email;
    
    public Integer getCodCurador() {
        return codCurador;
    }
    
    public void setCodCurador(Integer codCurador) {
        this.codCurador = codCurador;
    }
    
    public String getNomeCurador() {
        return nomeCurador;
    }
    
    public void setNomeCurador(String nomeCurador) {
        this.nomeCurador = nomeCurador;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public Double getSalario() {
        return salario;
    }
    
    public void setSalario(Double salario) {
        this.salario = salario;
    }
    
    public String getTitulacao() {
        return titulacao;
    }
    
    public void setTitulacao(String titulacao) {
        this.titulacao = titulacao;
    }
    
    public String getFormacao() {
        return formacao;
    }
    
    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }
    
    public String getTelefone() {
        return telefone;
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
}