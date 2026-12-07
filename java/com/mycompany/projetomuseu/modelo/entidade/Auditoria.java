package com.mycompany.projetomuseu.modelo.entidade;

import java.time.LocalDateTime;

public class Auditoria {
    private Integer codAuditoria;
    private String tabela;
    private String acao;
    private LocalDateTime dataHora;
    private String usuario;
    
    public Integer getCodAuditoria() {
        return codAuditoria;
    }
    
    public void setCodAuditoria(Integer codAuditoria) {
        this.codAuditoria = codAuditoria;
    }
    
    public String getTabela() {
        return tabela;
    }
    
    public void setTabela(String tabela) {
        this.tabela = tabela;
    }
    
    public String getAcao() {
        return acao;
    }
    
    public void setAcao(String acao) {
        this.acao = acao;
    }
    
    public LocalDateTime getDataHora() {
        return dataHora;
    }
    
    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
    
    public String getUsuario() {
        return usuario;
    }
    
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}