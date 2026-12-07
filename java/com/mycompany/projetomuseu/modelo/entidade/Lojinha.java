package com.mycompany.projetomuseu.modelo.entidade;

public class Lojinha {

    private Integer codLojinha;
    private String nomeLojinha;
    private String localizacao;
    private String telefone;

    private Funcionario funcionario_codFuncionario = new Funcionario();

    public Integer getCodLojinha() {
        return codLojinha;
    }

    public void setCodLojinha(Integer codLojinha) {
        this.codLojinha = codLojinha;
    }

    public String getNomeLojinha() {
        return nomeLojinha;
    }

    public void setNomeLojinha(String nomeLojinha) {
        this.nomeLojinha = nomeLojinha;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Funcionario getFuncionario_codFuncionario() {
        return funcionario_codFuncionario;
    }

    public void setFuncionario_codFuncionario(Funcionario funcionario_codFuncionario) {
        this.funcionario_codFuncionario = funcionario_codFuncionario;
    }
}
