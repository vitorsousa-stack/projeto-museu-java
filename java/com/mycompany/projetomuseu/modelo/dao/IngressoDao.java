package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Ingresso;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class IngressoDao extends GenericoDAO<Ingresso> {

    public void salvar(Ingresso objIngresso) {
        String sql = "INSERT INTO INGRESSO(tipo, classe, dataHora, valor, formaPagamento, visitante_codVisitante) VALUES(?, ?, ?, ?, ?, ?)";
        save(sql, objIngresso.getTipo(), objIngresso.getClasse(), objIngresso.getDataHora(), objIngresso.getValor(), objIngresso.getFormaPagamento(), objIngresso.getVisitante_codVisitante().getCodVisitante());
    }

    public void alterar(Ingresso objIngresso) {
        String sql = "UPDATE INGRESSO SET tipo=?, classe=?, dataHora=?, valor=?, formaPagamento=?, visitante_codVisitante=? WHERE codIngresso=?";
        save(sql, objIngresso.getTipo(), objIngresso.getClasse(), objIngresso.getDataHora(), objIngresso.getValor(), objIngresso.getFormaPagamento(), objIngresso.getVisitante_codVisitante().getCodVisitante(), objIngresso.getCodIngresso());
    }

    public void excluir(Ingresso objIngresso) {
        String sql = "DELETE FROM INGRESSO WHERE codIngresso=?";
        save(sql, objIngresso.getCodIngresso());
    }

    public List<Ingresso> buscarTodosIngressos() {
        String sql = "SELECT * FROM INGRESSO";
        return buscarTodos(sql, new IngressoRowMapper());
    }

    public Ingresso buscarIngressoPorId(int id) {
        String sql = "SELECT * FROM INGRESSO WHERE codIngresso=?";
        return buscarPorId(sql, new IngressoRowMapper(), id);
    }

    private static class IngressoRowMapper implements RowMapper<Ingresso> {

        VisitanteDao visitanteDao = new VisitanteDao();

        @Override
        public Ingresso mapRow(ResultSet rs) throws SQLException {
            Ingresso objIngresso = new Ingresso();
            objIngresso.setCodIngresso(rs.getInt("codIngresso"));
            objIngresso.setTipo(rs.getString("tipo"));
            objIngresso.setClasse(rs.getString("classe"));
            objIngresso.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());
            objIngresso.setValor(rs.getDouble("valor"));
            objIngresso.setFormaPagamento(rs.getString("formaPagamento"));
            
            objIngresso.setVisitante_codVisitante(visitanteDao.buscarVisitantePorId(rs.getInt("visitante_codVisitante")));

            System.out.println("Mapeando o objeto: " + objIngresso.toString());
            return objIngresso;
        }
    }
}