package com.mycompany.projetomuseu.modelo.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Exposicao {
    private Integer codExposicao;
    private String nomeExposicao;
    private String status;
    private String tema;
    private int classificacaoIndicativa;
    private String local;
    private String horarioAtivo;
    private LocalDate dataInicio;
    private LocalDate dataFim;

    private Funcionario funcionario_codFuncionario = new Funcionario();
    private Curador curador_codCurador = new Curador();

    public Integer getCodExposicao() {
        return codExposicao;
    }

    public void setCodExposicao(Integer codExposicao) {
        this.codExposicao = codExposicao;
    }

    public String getNomeExposicao() {
        return nomeExposicao;
    }

    public void setNomeExposicao(String nomeExposicao) {
        this.nomeExposicao = nomeExposicao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public int getClassificacaoIndicativa() {
        return classificacaoIndicativa;
    }

    public void setClassificacaoIndicativa(int classificacaoIndicativa) {
        this.classificacaoIndicativa = classificacaoIndicativa;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getHorarioAtivo() {
        return horarioAtivo;
    }

    public void setHorarioAtivo(String horarioAtivo) {
        this.horarioAtivo = horarioAtivo;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public Funcionario getFuncionario_codFuncionario() {
        return funcionario_codFuncionario;
    }

    public void setFuncionario_codFuncionario(Funcionario funcionario_codFuncionario) {
        this.funcionario_codFuncionario = funcionario_codFuncionario;
    }

    public Curador getCurador_codCurador() {
        return curador_codCurador;
    }

    public void setCurador_codCurador(Curador curador_codCurador) {
        this.curador_codCurador = curador_codCurador;
    }

    public String getDataInicioFormatado() {
        if (dataInicio == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataInicio.format(formatter);
    }
    
    public String getDataFimFormatado() {
        if (dataFim == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataFim.format(formatter);
    }
}