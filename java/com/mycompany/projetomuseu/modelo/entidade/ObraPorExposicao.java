package com.mycompany.projetomuseu.modelo.entidade;

public class ObraPorExposicao {
    
    private Integer codObraPorExposicao;
    private Obra obra_codObra = new Obra();
    private Exposicao exposicao_codExposicao = new Exposicao();

    public Integer getCodObraPorExposicao() {
        return codObraPorExposicao;
    }

    public void setCodObraPorExposicao(Integer codObraPorExposicao) {
        this.codObraPorExposicao = codObraPorExposicao;
    }

    public Obra getObra_codObra() {
        return obra_codObra;
    }

    public void setObra_codObra(Obra obra_codObra) {
        this.obra_codObra = obra_codObra;
    }

    public Exposicao getExposicao_codExposicao() {
        return exposicao_codExposicao;
    }

    public void setExposicao_codExposicao(Exposicao exposicao_codExposicao) {
        this.exposicao_codExposicao = exposicao_codExposicao;
    }
}