package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Lojinha;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class LojinhaDao extends GenericoDAO<Lojinha> {

    public void salvar(Lojinha objLojinha) {
        String sql = "INSERT INTO LOJINHA(nomeLojinha, localizacao, telefone, funcionario_codFuncionario) VALUES(?, ?, ?, ?)";
        save(sql, objLojinha.getNomeLojinha(), objLojinha.getLocalizacao(), objLojinha.getTelefone(), objLojinha.getFuncionario_codFuncionario().getCodFuncionario());
    }

    public void alterar(Lojinha objLojinha) {
        String sql = "UPDATE LOJINHA SET nomeLojinha=?, localizacao=?, telefone=?, funcionario_codFuncionario=? WHERE codLojinha=?";
        save(sql, objLojinha.getNomeLojinha(), objLojinha.getLocalizacao(), objLojinha.getTelefone(), objLojinha.getFuncionario_codFuncionario().getCodFuncionario(), objLojinha.getCodLojinha());
    }

    public void excluir(Lojinha objLojinha) {
        String sql = "DELETE FROM LOJINHA WHERE codLojinha=?";
        save(sql, objLojinha.getCodLojinha());
    }

    public List<Lojinha> buscarTodasLojinhas() {
        String sql = "SELECT * FROM LOJINHA";
        return buscarTodos(sql, new LojinhaRowMapper());
    }

    public Lojinha buscarLojinhaPorId(int id) {
        String sql = "SELECT * FROM LOJINHA WHERE codLojinha=?";
        return buscarPorId(sql, new LojinhaRowMapper(), id);
    }

    private static class LojinhaRowMapper implements RowMapper<Lojinha> {

        FuncionarioDao funcionarioDao = new FuncionarioDao();

        @Override
        public Lojinha mapRow(ResultSet rs) throws SQLException {
            Lojinha objLojinha = new Lojinha();
            objLojinha.setCodLojinha(rs.getInt("codLojinha"));
            objLojinha.setNomeLojinha(rs.getString("nomeLojinha"));
            objLojinha.setLocalizacao(rs.getString("localizacao"));
            objLojinha.setTelefone(rs.getString("telefone"));
            
            objLojinha.setFuncionario_codFuncionario(funcionarioDao.buscarFuncionarioPorId(rs.getInt("funcionario_codFuncionario")));

            System.out.println("Mapeando o objeto: " + objLojinha.toString());
            return objLojinha;
        }
    }
}