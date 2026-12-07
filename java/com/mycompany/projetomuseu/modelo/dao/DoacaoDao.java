package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Doacao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class DoacaoDao extends GenericoDAO<Doacao> {

    public void salvar(Doacao objDoacao) {
        String sql = "INSERT INTO DOACAO(dataHora, tipo, materiais, valor, obra_codObra) VALUES(?, ?, ?, ?, ?)";
        save(sql, objDoacao.getDataHora(), objDoacao.getTipo(), objDoacao.getMateriais(), objDoacao.getValor(), objDoacao.getObra_codObra().getCodObra());
    }

    public void alterar(Doacao objDoacao) {
        String sql = "UPDATE DOACAO SET dataHora=?, tipo=?, materiais=?, valor=?, obra_codObra=? WHERE codDoacao=?";
        save(sql, objDoacao.getDataHora(), objDoacao.getTipo(), objDoacao.getMateriais(), objDoacao.getValor(), objDoacao.getObra_codObra().getCodObra(), objDoacao.getCodDoacao());
    }

    public void excluir(Doacao objDoacao) {
        String sql = "DELETE FROM DOACAO WHERE codDoacao=?";
        save(sql, objDoacao.getCodDoacao());
    }

    public List<Doacao> buscarTodasDoacoes() {
        String sql = "SELECT * FROM DOACAO";
        return buscarTodos(sql, new DoacaoRowMapper());
    }

    public Doacao buscarDoacaoPorId(int id) {
        String sql = "SELECT * FROM DOACAO WHERE codDoacao=?";
        return buscarPorId(sql, new DoacaoRowMapper(), id);
    }

    private static class DoacaoRowMapper implements RowMapper<Doacao> {

        ObraDao obraDao = new ObraDao();

        @Override
        public Doacao mapRow(ResultSet rs) throws SQLException {
            Doacao objDoacao = new Doacao();
            objDoacao.setCodDoacao(rs.getInt("codDoacao"));
            objDoacao.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());
            objDoacao.setTipo(rs.getString("tipo"));
            objDoacao.setMateriais(rs.getString("materiais"));
            objDoacao.setValor(rs.getDouble("valor"));
            
            objDoacao.setObra_codObra(obraDao.buscarObraPorId(rs.getInt("obra_codObra")));

            System.out.println("Mapeando o objeto: " + objDoacao.toString());
            return objDoacao;
        }
    }
}