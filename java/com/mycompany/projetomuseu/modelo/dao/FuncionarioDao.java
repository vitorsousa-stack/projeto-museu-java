package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioDao extends GenericoDAO<Funcionario> {

    public void salvar(Funcionario objFuncionario) {
        String sql = "INSERT INTO FUNCIONARIO(nomeFuncionario, cpf, nascimento, dataContratacao, dataDemissao, telefone, email, cidade, uf, cargo_codCargo) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        save(sql, objFuncionario.getNomeFuncionario(), objFuncionario.getCpf(), objFuncionario.getNascimento(), objFuncionario.getDataContratacao(), objFuncionario.getDataDemissao(), objFuncionario.getTelefone(), objFuncionario.getEmail(), objFuncionario.getCidade(), objFuncionario.getUf(), objFuncionario.getCargo_codCargo().getCodCargo());
    }

    public void alterar(Funcionario objFuncionario) {
        String sql = "UPDATE FUNCIONARIO SET nomeFuncionario=?, cpf=?, nascimento=?, dataContratacao=?, dataDemissao=?, telefone=?, email=?, cidade=?, uf=?, cargo_codCargo=? WHERE codFuncionario=?";
        save(sql, objFuncionario.getNomeFuncionario(), objFuncionario.getCpf(), objFuncionario.getNascimento(), objFuncionario.getDataContratacao(), objFuncionario.getDataDemissao(), objFuncionario.getTelefone(), objFuncionario.getEmail(), objFuncionario.getCidade(), objFuncionario.getUf(), objFuncionario.getCargo_codCargo().getCodCargo(), objFuncionario.getCodFuncionario());
    }

    public void excluir(Funcionario objFuncionario) {
        String sql = "DELETE FROM FUNCIONARIO WHERE codFuncionario=?";
        save(sql, objFuncionario.getCodFuncionario());
    }

    public List<Funcionario> buscarTodosFuncionarios() {
        String sql = "SELECT * FROM FUNCIONARIO";
        return buscarTodos(sql, new FuncionarioRowMapper());
    }

    public Funcionario buscarFuncionarioPorId(int id) {
        String sql = "SELECT * FROM FUNCIONARIO WHERE codFuncionario=?";
        return buscarPorId(sql, new FuncionarioRowMapper(), id);
    }

    private static class FuncionarioRowMapper implements RowMapper<Funcionario> {

        CargoDao cargoDao = new CargoDao();

        @Override
        public Funcionario mapRow(ResultSet rs) throws SQLException {
            Funcionario objFuncionario = new Funcionario();
            objFuncionario.setCodFuncionario(rs.getInt("codFuncionario"));
            objFuncionario.setNomeFuncionario(rs.getString("nomeFuncionario"));
            objFuncionario.setCpf(rs.getString("cpf"));
            objFuncionario.setNascimento(rs.getDate("nascimento") != null ? rs.getDate("nascimento").toLocalDate() : null);
            objFuncionario.setDataContratacao(rs.getDate("dataContratacao") != null ? rs.getDate("dataContratacao").toLocalDate() : null);
            objFuncionario.setDataDemissao(rs.getDate("dataDemissao") != null ? rs.getDate("dataDemissao").toLocalDate() : null);
            objFuncionario.setTelefone(rs.getString("telefone"));
            objFuncionario.setEmail(rs.getString("email"));
            objFuncionario.setCidade(rs.getString("cidade"));
            objFuncionario.setUf(rs.getString("uf"));

            objFuncionario.setCargo_codCargo(cargoDao.buscarCargoPorId(rs.getInt("cargo_codCargo")));

            System.out.println("Mapeando o objeto: " + objFuncionario.toString());
            return objFuncionario;
        }

    }
}
