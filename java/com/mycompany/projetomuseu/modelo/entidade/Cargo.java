package com.mycompany.projetomuseu.modelo.entidade;

public class Cargo {
    private Integer codCargo;
    private String nomeCargo;
    private Double salarioInicial;
    private String cargaHoraria;
    private String descricao;

    public Integer getCodCargo() {
        return codCargo;
    }

    public void setCodCargo(Integer codCargo) {
        this.codCargo = codCargo;
    }

    public String getNomeCargo() {
        return nomeCargo;
    }

    public void setNomeCargo(String nomeCargo) {
        this.nomeCargo = nomeCargo;
    }

    public Double getSalarioInicial() {
        return salarioInicial;
    }

    public void setSalarioInicial(Double salario) {
        this.salarioInicial = salario;
    }

    public String getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(String cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}