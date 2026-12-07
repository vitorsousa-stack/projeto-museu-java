package com.mycompany.projetomuseu.modelo.entidade;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ingresso {
    
    private Integer codIngresso;
    private String tipo; 
    private String classe;
    private LocalDateTime dataHora; 
    private Double valor;
    private String formaPagamento;
    
    private Visitante visitante_codVisitante = new Visitante();

    public Integer getCodIngresso() {
        return codIngresso;
    }

    public void setCodIngresso(Integer codIngresso) {
        this.codIngresso = codIngresso;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Visitante getVisitante_codVisitante() {
        return visitante_codVisitante;
    }

    public void setVisitante_codVisitante(Visitante visitante_codVisitante) {
        this.visitante_codVisitante = visitante_codVisitante;
    }

    public String getDataHoraFormatado() {
        if (dataHora == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataHora.format(formatter);
    }
}