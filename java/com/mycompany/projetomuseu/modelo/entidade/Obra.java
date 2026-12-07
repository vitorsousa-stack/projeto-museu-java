package com.mycompany.projetomuseu.modelo.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Obra {

    private Integer codObra;
    private String nomeObra;
    private LocalDate criacao;
    private String periodoArtistico;
    private String tecnicas;
    private String descricao;
    private Double cmLargura;
    private Double cmAltura;
    private Double cmProfundidade;
    private Double kgPeso;
    private Double valor;
    private LocalDate aquisicao;

    private Categoria categoria_codCategoria = new Categoria();
    private Artista artista_codArtista = new Artista();

    public Integer getCodObra() {
        return codObra;
    }

    public void setCodObra(Integer codObra) {
        this.codObra = codObra;
    }

    public String getNomeObra() {
        return nomeObra;
    }

    public void setNomeObra(String nomeObra) {
        this.nomeObra = nomeObra;
    }

    public LocalDate getCriacao() {
        return criacao;
    }

    public void setCriacao(LocalDate criacao) {
        this.criacao = criacao;
    }

    public String getPeriodoArtistico() {
        return periodoArtistico;
    }

    public void setPeriodoArtistico(String periodoArtistico) {
        this.periodoArtistico = periodoArtistico;
    }

    public String getTecnicas() {
        return tecnicas;
    }

    public void setTecnicas(String tecnicas) {
        this.tecnicas = tecnicas;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getCmLargura() {
        return cmLargura;
    }

    public void setCmLargura(Double cmLargura) {
        this.cmLargura = cmLargura;
    }

    public Double getCmAltura() {
        return cmAltura;
    }

    public void setCmAltura(Double cmAltura) {
        this.cmAltura = cmAltura;
    }

    public Double getCmProfundidade() {
        return cmProfundidade;
    }

    public void setCmProfundidade(Double cmProfundidade) {
        this.cmProfundidade = cmProfundidade;
    }

    public Double getKgPeso() {
        return kgPeso;
    }

    public void setKgPeso(Double kgPeso) {
        this.kgPeso = kgPeso;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public LocalDate getAquisicao() {
        return aquisicao;
    }

    public void setAquisicao(LocalDate aquisicao) {
        this.aquisicao = aquisicao;
    }

    public Categoria getCategoria_codCategoria() {
        return categoria_codCategoria;
    }

    public void setCategoria_codCategoria(Categoria categoria_codCategoria) {
        this.categoria_codCategoria = categoria_codCategoria;
    }

    public Artista getArtista_codArtista() {
        return artista_codArtista;
    }

    public void setArtista_codArtista(Artista artista_codArtista) {
        this.artista_codArtista = artista_codArtista;
    }

    public String getCriacaoFormatado() {
        if (criacao == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return criacao.format(formatter);
    }

    public String getAquisicaoFormatado() {
        if (aquisicao == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return aquisicao.format(formatter);
    }
}
