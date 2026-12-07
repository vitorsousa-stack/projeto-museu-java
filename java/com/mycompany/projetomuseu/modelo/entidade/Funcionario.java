package com.mycompany.projetomuseu.modelo.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Funcionario {

    private Integer codFuncionario;
    private String nomeFuncionario;
    private String cpf;
    private LocalDate nascimento;
    private LocalDate dataContratacao;
    private LocalDate dataDemissao;
    private String telefone;
    private String email;
    private String cidade;
    private String uf;

    private Cargo cargo_codCargo = new Cargo();

    public Integer getCodFuncionario() {
        return codFuncionario;
    }

    public void setCodFuncionario(Integer codFuncionario) {
        this.codFuncionario = codFuncionario;
    }

    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public void setNomeFuncionario(String nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public void setNascimento(LocalDate nascimento) {
        this.nascimento = nascimento;
    }

    public LocalDate getDataContratacao() {
        return dataContratacao;
    }

    public void setDataContratacao(LocalDate dataContratacao) {
        this.dataContratacao = dataContratacao;
    }

    public LocalDate getDataDemissao() {
        return dataDemissao;
    }

    public void setDataDemissao(LocalDate dataDemissao) {
        this.dataDemissao = dataDemissao;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public Cargo getCargo_codCargo() {
        return cargo_codCargo;
    }

    public void setCargo_codCargo(Cargo cargo_codCargo) {
        this.cargo_codCargo = cargo_codCargo;
    }

    public String getNascimentoFormatado() {
        if (nascimento == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return nascimento.format(formatter);
    }

    public String getDataContratacaoFormatado() {
        if (dataContratacao == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataContratacao.format(formatter);
    }

    public String getDataDemissaoFormatado() {
        if (dataDemissao == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataDemissao.format(formatter);
    }
}
