package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Venda;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class VendaDao extends GenericoDAO<Venda> {

    public void salvar(Venda objVenda) {
        String sql = "INSERT INTO VENDA(data, visitante_codVisitante, lojinha_codLojinha) VALUES(?, ?, ?)";
        save(sql, objVenda.getData(), objVenda.getVisitante_codVisitante().getCodVisitante(), objVenda.getLojinha_codLojinha().getCodLojinha());
    }

    public void alterar(Venda objVenda) {
        String sql = "UPDATE VENDA SET data=?, visitante_codVisitante=?, lojinha_codLojinha=? WHERE codVenda=?";
        save(sql, objVenda.getData(), objVenda.getVisitante_codVisitante().getCodVisitante(), objVenda.getLojinha_codLojinha().getCodLojinha(), objVenda.getCodVenda());
    }

    public void excluir(Venda objVenda) {
        String sql = "DELETE FROM VENDA WHERE codVenda=?";
        save(sql, objVenda.getCodVenda());
    }

    public List<Venda> buscarTodasVendas() {
        String sql = "SELECT * FROM VENDA";
        return buscarTodos(sql, new VendaRowMapper());
    }

    public Venda buscarVendaPorId(int id) {
        String sql = "SELECT * FROM VENDA WHERE codVenda=?";
        return buscarPorId(sql, new VendaRowMapper(), id);
    }

    public Venda buscarUltimaVenda() { //Busca a última venda cadastrada no banco de dados.
        String sql = "SELECT * FROM VENDA ORDER BY codVenda DESC LIMIT 1";
        List<Venda> vendas = buscarTodos(sql, new VendaRowMapper());
        return vendas.isEmpty() ? null : vendas.get(0);
    }

    private static class VendaRowMapper implements RowMapper<Venda> {

        VisitanteDao visitanteDao = new VisitanteDao();
        LojinhaDao lojinhaDao = new LojinhaDao();

        @Override
        public Venda mapRow(ResultSet rs) throws SQLException {
            Venda objVenda = new Venda();
            objVenda.setCodVenda(rs.getInt("codVenda"));
            objVenda.setData(rs.getDate("data").toLocalDate());
            objVenda.setVisitante_codVisitante(visitanteDao.buscarVisitantePorId(rs.getInt("visitante_codVisitante")));
            objVenda.setLojinha_codLojinha(lojinhaDao.buscarLojinhaPorId(rs.getInt("lojinha_codLojinha")));

            System.out.println("Mapeando o objeto Venda: " + objVenda.getCodVenda());
            return objVenda;
        }
    }
}
