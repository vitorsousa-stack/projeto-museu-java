package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Produto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ProdutoDao extends GenericoDAO<Produto> {

    public void salvar(Produto objProduto) {
        String sql = "INSERT INTO PRODUTO(nomeProduto, categoria, preco, descricao, lojinha_codLojinha) VALUES(?, ?, ?, ?, ?)";
        save(sql, objProduto.getNomeProduto(), objProduto.getCategoria(), objProduto.getPreco(), objProduto.getDescricao(), objProduto.getLojinha().getCodLojinha());
    }

    public void alterar(Produto objProduto) {
        String sql = "UPDATE PRODUTO SET nomeProduto=?, categoria=?, preco=?, descricao=?, lojinha_codLojinha=? WHERE codProduto=?";
        save(sql, objProduto.getNomeProduto(), objProduto.getCategoria(), objProduto.getPreco(), objProduto.getDescricao(), objProduto.getLojinha().getCodLojinha(), objProduto.getCodProduto());
    }

    public void excluir(Produto objProduto) {
        String sql = "DELETE FROM PRODUTO WHERE codProduto=?";
        save(sql, objProduto.getCodProduto());
    }

    public List<Produto> buscarTodosProdutos() {
        String sql = "SELECT * FROM PRODUTO";
        return buscarTodos(sql, new ProdutoRowMapper());
    }

    public Produto buscarProdutoPorId(int id) {
        String sql = "SELECT * FROM PRODUTO WHERE codProduto=?";
        return buscarPorId(sql, new ProdutoRowMapper(), id);
    }

    private static class ProdutoRowMapper implements RowMapper<Produto> {

        LojinhaDao lojinhaDao = new LojinhaDao();

        @Override
        public Produto mapRow(ResultSet rs) throws SQLException {
            Produto objProduto = new Produto();
            objProduto.setCodProduto(rs.getInt("codProduto"));
            objProduto.setNomeProduto(rs.getString("nomeProduto"));
            objProduto.setCategoria(rs.getString("categoria"));
            objProduto.setPreco(rs.getDouble("preco"));
            objProduto.setDescricao(rs.getString("descricao"));
            
            objProduto.setLojinha(lojinhaDao.buscarLojinhaPorId(rs.getInt("lojinha_codLojinha")));

            System.out.println("Mapeando o objeto: " + objProduto.toString());
            return objProduto;
        }
    }
}