package com.mycompany.projetomuseu.modelo.entidade;

public class Categoria {
    private Integer codCategoria;
    private String nomeCategoria;
    private String descricao;
    
    public Integer getCodCategoria() {
        return codCategoria;
    }
    
    public void setCodCategoria(Integer codCategoria) {
        this.codCategoria = codCategoria;
    }
    
    public String getNomeCategoria() {
        return nomeCategoria;
    }
    
    public void setNomeCategoria(String nomeCategoria) {
        this.nomeCategoria = nomeCategoria;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}