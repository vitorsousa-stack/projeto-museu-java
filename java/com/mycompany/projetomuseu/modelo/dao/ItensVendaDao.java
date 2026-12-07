package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.ItensVenda;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItensVendaDao extends GenericoDAO<ItensVenda> {

    public void salvar(ItensVenda objItensVenda) {
        String sql = "INSERT INTO ITENSVENDA(valor, quantidade, produto_codProduto, venda_codVenda) VALUES(?, ?, ?, ?)";
        save(sql, objItensVenda.getValor(), objItensVenda.getQuantidade(), objItensVenda.getProduto_codProduto().getCodProduto(), objItensVenda.getVenda_codVenda().getCodVenda());
    }

    public void alterar(ItensVenda objItensVenda) {
        String sql = "UPDATE ITENSVENDA SET valor=?, quantidade=?, produto_codProduto=?, venda_codVenda=? WHERE codItensVenda=?";
        save(sql, objItensVenda.getValor(), objItensVenda.getQuantidade(), objItensVenda.getProduto_codProduto().getCodProduto(), objItensVenda.getVenda_codVenda().getCodVenda(), objItensVenda.getCodItensVenda());
    }

    public void excluir(ItensVenda objItensVenda) {
        String sql = "DELETE FROM ITENSVENDA WHERE codItensVenda=?";
        save(sql, objItensVenda.getCodItensVenda());
    }
    
    public void excluirPorVenda(int codVenda) {
        String sql = "DELETE FROM ITENSVENDA WHERE venda_codVenda=?";
        save(sql, codVenda);
    }

    public List<ItensVenda> buscarTodosItensVenda() {
        String sql = "SELECT * FROM ITENSVENDA";
        return buscarTodos(sql, new ItensVendaRowMapper());
    }
    
    public List<ItensVenda> buscarItensPorVendaManual(int codVenda) { // Método Busca Manual
        String sql = "SELECT * FROM ITENSVENDA WHERE venda_codVenda=" + codVenda;
        return buscarTodos(sql, new ItensVendaRowMapper());
    }

    public ItensVenda buscarItensVendaPorId(int id) {
        String sql = "SELECT * FROM ITENSVENDA WHERE codItensVenda=?";
        return buscarPorId(sql, new ItensVendaRowMapper(), id);
    }

    private static class ItensVendaRowMapper implements RowMapper<ItensVenda> {

        ProdutoDao produtoDao = new ProdutoDao();
        VendaDao vendaDao = new VendaDao();

        @Override
        public ItensVenda mapRow(ResultSet rs) throws SQLException {
            ItensVenda objItensVenda = new ItensVenda();
            objItensVenda.setCodItensVenda(rs.getInt("codItensVenda"));
            objItensVenda.setValor(rs.getDouble("valor"));
            objItensVenda.setQuantidade(rs.getInt("quantidade"));
            objItensVenda.setProduto_codProduto(produtoDao.buscarProdutoPorId(rs.getInt("produto_codProduto")));
            objItensVenda.setVenda_codVenda(vendaDao.buscarVendaPorId(rs.getInt("venda_codVenda")));

            System.out.println("Mapeando o objeto ItensVenda: " + objItensVenda.getCodItensVenda());
            return objItensVenda;
        }
    }
}