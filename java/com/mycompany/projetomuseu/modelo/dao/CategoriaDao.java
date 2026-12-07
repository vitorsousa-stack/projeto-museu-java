package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Categoria;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CategoriaDao extends GenericoDAO<Categoria> {

    public void salvar(Categoria objCategoria) {
        String sql = "INSERT INTO CATEGORIA(nomeCategoria, descricao) VALUES(?, ?)";
        save(sql, objCategoria.getNomeCategoria(), objCategoria.getDescricao());
    }

    public void alterar(Categoria objCategoria) {
        String sql = "UPDATE CATEGORIA SET nomeCategoria=?, descricao=? WHERE codCategoria=?";
        save(sql, objCategoria.getNomeCategoria(), objCategoria.getDescricao(), objCategoria.getCodCategoria());
    }

    public void excluir(Categoria objCategoria) {
        String sql = "DELETE FROM CATEGORIA WHERE codCategoria=?";
        save(sql, objCategoria.getCodCategoria());
    }

    public List<Categoria> buscarTodasCategorias() {
        String sql = "SELECT * FROM CATEGORIA";
        return buscarTodos(sql, new CategoriaRowMapper());
    }

    public Categoria buscarCategoriaPorId(int id) {
        String sql = "SELECT * FROM CATEGORIA WHERE codCategoria=?";
        return buscarPorId(sql, new CategoriaRowMapper(), id);
    }

    private static class CategoriaRowMapper implements RowMapper<Categoria> {

        @Override
        public Categoria mapRow(ResultSet rs) throws SQLException {
            Categoria objCategoria = new Categoria();
            objCategoria.setCodCategoria(rs.getInt("codCategoria"));
            objCategoria.setNomeCategoria(rs.getString("nomeCategoria"));
            objCategoria.setDescricao(rs.getString("descricao"));

            System.out.println("Mapeando o objeto: " + objCategoria.toString());
            return objCategoria;
        }
    }
}