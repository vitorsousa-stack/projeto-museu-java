package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Curador;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CuradorDao extends GenericoDAO<Curador> {

    public void salvar(Curador objCurador) {
        String sql = "INSERT INTO CURADOR(nomeCurador, cpf, salario, titulacao, formacao, telefone, email) VALUES(?, ?, ?, ?, ?, ?, ?)";
        save(sql, objCurador.getNomeCurador(), objCurador.getCpf(), objCurador.getSalario(), objCurador.getTitulacao(), objCurador.getFormacao(), objCurador.getTelefone(), objCurador.getEmail());
    }

    public void alterar(Curador objCurador) {
        String sql = "UPDATE CURADOR SET nomeCurador=?, cpf=?, salario=?, titulacao=?, formacao=?, telefone=?, email=? WHERE codCurador=?";
        save(sql, objCurador.getNomeCurador(), objCurador.getCpf(), objCurador.getSalario(), objCurador.getTitulacao(), objCurador.getFormacao(), objCurador.getTelefone(), objCurador.getEmail(), objCurador.getCodCurador());
    }

    public void excluir(Curador objCurador) {
        String sql = "DELETE FROM CURADOR WHERE codCurador=?";
        save(sql, objCurador.getCodCurador());
    }

    public List<Curador> buscarTodosCuradores() {
        String sql = "SELECT * FROM CURADOR";
        return buscarTodos(sql, new CuradorRowMapper());
    }

    public Curador buscarCuradorPorId(int id) {
        String sql = "SELECT * FROM CURADOR WHERE codCurador=?";
        return buscarPorId(sql, new CuradorRowMapper(), id);
    }

    private static class CuradorRowMapper implements RowMapper<Curador> {

        @Override
        public Curador mapRow(ResultSet rs) throws SQLException {
            Curador objCurador = new Curador();
            objCurador.setCodCurador(rs.getInt("codCurador"));
            objCurador.setNomeCurador(rs.getString("nomeCurador"));
            objCurador.setCpf(rs.getString("cpf"));
            objCurador.setSalario(rs.getDouble("salario"));
            objCurador.setTitulacao(rs.getString("titulacao"));
            objCurador.setFormacao(rs.getString("formacao"));
            objCurador.setTelefone(rs.getString("telefone"));
            objCurador.setEmail(rs.getString("email"));

            System.out.println("Mapeando o objeto: " + objCurador.toString());
            return objCurador;
        }
    }
}