package com.mycompany.projetomuseu.modelo.entidade;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Doacao {
    private Integer codDoacao;
    private LocalDateTime dataHora;
    private String tipo;
    private String materiais;
    private Double valor;

    private Obra obra_codObra = new Obra();

    public Integer getCodDoacao() {
        return codDoacao;
    }

    public void setCodDoacao(Integer codDoacao) {
        this.codDoacao = codDoacao;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMateriais() {
        return materiais;
    }

    public void setMateriais(String materiais) {
        this.materiais = materiais;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Obra getObra_codObra() {
        return obra_codObra;
    }

    public void setObra_codObra(Obra obra_codObra) {
        this.obra_codObra = obra_codObra;
    }

    public String getDataHoraFormatado() {
        if (dataHora == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataHora.format(formatter);
    }
}
