package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.ObraPorExposicao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ObraPorExposicaoDao extends GenericoDAO<ObraPorExposicao> {

    public void salvar(ObraPorExposicao objObraPorExposicao) {
        String sql = "INSERT INTO OBRAPOREXPOSICAO(obra_codObra, exposicao_codExposicao) VALUES(?, ?)";
        save(sql, objObraPorExposicao.getObra_codObra().getCodObra(), objObraPorExposicao.getExposicao_codExposicao().getCodExposicao());
    }

    public void excluir(ObraPorExposicao objObraPorExposicao) {
        String sql = "DELETE FROM OBRAPOREXPOSICAO WHERE codObraPorExposicao=?";
        save(sql, objObraPorExposicao.getCodObraPorExposicao());
    }
    
    public void excluirPorObra(int codObra) {
        String sql = "DELETE FROM OBRAPOREXPOSICAO WHERE obra_codObra=?";
        save(sql, codObra);
    }
    
    public void excluirPorExposicao(int codExposicao) {
        String sql = "DELETE FROM OBRAPOREXPOSICAO WHERE exposicao_codExposicao=?";
        save(sql, codExposicao);
    }

    public List<ObraPorExposicao> buscarTodos() {
        String sql = "SELECT * FROM OBRAPOREXPOSICAO";
        return buscarTodos(sql, new ObraPorExposicaoRowMapper());
    }
    
    public List<ObraPorExposicao> buscarPorObra(int codObra) {
        String sql = "SELECT * FROM OBRAPOREXPOSICAO WHERE obra_codObra=" + codObra;
        return buscarTodos(sql, new ObraPorExposicaoRowMapper());
    }
    
    public List<ObraPorExposicao> buscarPorExposicao(int codExposicao) {
        String sql = "SELECT * FROM OBRAPOREXPOSICAO WHERE exposicao_codExposicao=" + codExposicao;
        return buscarTodos(sql, new ObraPorExposicaoRowMapper());
    }

    public ObraPorExposicao buscarPorId(int id) {
        String sql = "SELECT * FROM OBRAPOREXPOSICAO WHERE codObraPorExposicao=?";
        return buscarPorId(sql, new ObraPorExposicaoRowMapper(), id);
    }

    private static class ObraPorExposicaoRowMapper implements RowMapper<ObraPorExposicao> {

        ObraDao obraDao = new ObraDao();
        ExposicaoDao exposicaoDao = new ExposicaoDao();

        @Override
        public ObraPorExposicao mapRow(ResultSet rs) throws SQLException {
            ObraPorExposicao objObraPorExposicao = new ObraPorExposicao();
            objObraPorExposicao.setCodObraPorExposicao(rs.getInt("codObraPorExposicao"));
            objObraPorExposicao.setObra_codObra(obraDao.buscarObraPorId(rs.getInt("obra_codObra")));
            objObraPorExposicao.setExposicao_codExposicao(exposicaoDao.buscarExposicaoPorId(rs.getInt("exposicao_codExposicao")));

            System.out.println("Mapeando ObraPorExposicao: " + objObraPorExposicao.getCodObraPorExposicao());
            return objObraPorExposicao;
        }
    }
}