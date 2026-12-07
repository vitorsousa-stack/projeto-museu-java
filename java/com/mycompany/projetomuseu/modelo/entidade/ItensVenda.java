package com.mycompany.projetomuseu.modelo.entidade;

public class ItensVenda {
    
    private Integer codItensVenda;
    private Double valor;
    private int quantidade;
    private Produto produto_codProduto = new Produto();
    private Venda venda_codVenda = new Venda();

    public Integer getCodItensVenda() {
        return codItensVenda;
    }

    public void setCodItensVenda(Integer codItensVenda) {
        this.codItensVenda = codItensVenda;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Produto getProduto_codProduto() {
        return produto_codProduto;
    }

    public void setProduto_codProduto(Produto produto_codProduto) {
        this.produto_codProduto = produto_codProduto;
    }

    public Venda getVenda_codVenda() {
        return venda_codVenda;
    }

    public void setVenda_codVenda(Venda venda_codVenda) {
        this.venda_codVenda = venda_codVenda;
    }
}