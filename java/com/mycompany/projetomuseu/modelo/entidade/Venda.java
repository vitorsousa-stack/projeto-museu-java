package com.mycompany.projetomuseu.modelo.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Venda {

    private Integer codVenda;
    private LocalDate data;
    private Visitante visitante_codVisitante = new Visitante();
    private Lojinha lojinha_codLojinha = new Lojinha();

    public Integer getCodVenda() {
        return codVenda;
    }

    public void setCodVenda(Integer codVenda) {
        this.codVenda = codVenda;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Visitante getVisitante_codVisitante() {
        return visitante_codVisitante;
    }

    public void setVisitante_codVisitante(Visitante visitante_codVisitante) {
        this.visitante_codVisitante = visitante_codVisitante;
    }

    public Lojinha getLojinha_codLojinha() {
        return lojinha_codLojinha;
    }

    public void setLojinha_codLojinha(Lojinha lojinha_codLojinha) {
        this.lojinha_codLojinha = lojinha_codLojinha;
    }

    public String getDataFormatado() {
        if (data == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data.format(formatter);
    }
}
