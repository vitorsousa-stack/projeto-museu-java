package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Visitante;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class VisitanteDao extends GenericoDAO<Visitante> {

    public void salvar(Visitante objVisitante) {
        String sql = "INSERT INTO VISITANTE(nomeVisitante, cpf, nascimento, telefone, email) VALUES(?, ?, ?, ?, ?)";
        save(sql, objVisitante.getNomeVisitante(), objVisitante.getCpf(), objVisitante.getNascimento(), objVisitante.getTelefone(), objVisitante.getEmail());
    }

    public void alterar(Visitante objVisitante) {
        String sql = "UPDATE VISITANTE SET nomeVisitante=?, cpf=?, nascimento=?, telefone=?, email=? WHERE codVisitante=?";
        save(sql, objVisitante.getNomeVisitante(), objVisitante.getCpf(), objVisitante.getNascimento(), objVisitante.getTelefone(), objVisitante.getEmail(), objVisitante.getCodVisitante());
    }

    public void excluir(Visitante objVisitante) {
        String sql = "DELETE FROM VISITANTE WHERE codVisitante=?";
        save(sql, objVisitante.getCodVisitante());
    }

    public List<Visitante> buscarTodosVisitantes() {
        String sql = "SELECT * FROM VISITANTE";
        return buscarTodos(sql, new VisitanteRowMapper());
    }

    public Visitante buscarVisitantePorId(int id) {
        String sql = "SELECT * FROM VISITANTE WHERE codVisitante=?";
        return buscarPorId(sql, new VisitanteRowMapper(), id);
    }

    private static class VisitanteRowMapper implements RowMapper<Visitante> {

        @Override
        public Visitante mapRow(ResultSet rs) throws SQLException {
            Visitante objVisitante = new Visitante();
            objVisitante.setCodVisitante(rs.getInt("codVisitante"));
            objVisitante.setNomeVisitante(rs.getString("nomeVisitante"));
            objVisitante.setCpf(rs.getString("cpf"));
            objVisitante.setNascimento(rs.getDate("nascimento").toLocalDate());
            objVisitante.setTelefone(rs.getString("telefone"));
            objVisitante.setEmail(rs.getString("email"));

            System.out.println("Mapeando o objeto: " + objVisitante.toString());
            return objVisitante;
        }
    }
}