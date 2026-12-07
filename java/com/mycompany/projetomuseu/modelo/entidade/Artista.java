package com.mycompany.projetomuseu.modelo.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Artista {

    private Integer codArtista;
    private String nomeArtista;
    private String nacionalidade;
    private LocalDate nascimento;
    private LocalDate falecimento;
    private String biografia;

    public Integer getCodArtista() {
        return codArtista;
    }

    public void setCodArtista(Integer codArtista) {
        this.codArtista = codArtista;
    }

    public String getNomeArtista() {
        return nomeArtista;
    }

    public void setNomeArtista(String nomeArtista) {
        this.nomeArtista = nomeArtista;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public void setNascimento(LocalDate nascimento) {
        this.nascimento = nascimento;
    }

    public LocalDate getFalecimento() {
        return falecimento;
    }

    public void setFalecimento(LocalDate falecimento) {
        this.falecimento = falecimento;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public String getNascimentoFormatado() {
        if (nascimento == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return nascimento.format(formatter);
    }

    public String getFalecimentoFormatado() {
        if (falecimento == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return falecimento.format(formatter);
    }
}
