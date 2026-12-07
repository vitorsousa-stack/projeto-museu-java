package com.mycompany.projetomuseu.modelo.entidade;

public class Produto {
    private Integer codProduto;
    private String nomeProduto;
    private String categoria;
    private Double preco;
    private String descricao;
    
    private Lojinha lojinha = new Lojinha();

    public Integer getCodProduto() {
        return codProduto;
    }

    public void setCodProduto(Integer codProduto) {
        this.codProduto = codProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Lojinha getLojinha() {
        return lojinha;
    }

    public void setLojinha(Lojinha lojinha) {
        this.lojinha = lojinha;
    }

    
}