package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Exposicao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ExposicaoDao extends GenericoDAO<Exposicao> {

    public void salvar(Exposicao objExposicao) {
        String sql = "INSERT INTO EXPOSICAO(nomeExposicao, status, tema, classificacaoIndicativa, local, horarioAtivo, dataInicio, dataFim, funcionario_codFuncionario, curador_codCurador) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        save(sql, objExposicao.getNomeExposicao(), objExposicao.getStatus(), objExposicao.getTema(), objExposicao.getClassificacaoIndicativa(), objExposicao.getLocal(), objExposicao.getHorarioAtivo(), objExposicao.getDataInicio(), objExposicao.getDataFim(), objExposicao.getFuncionario_codFuncionario().getCodFuncionario(), objExposicao.getCurador_codCurador().getCodCurador());
    }

    public void alterar(Exposicao objExposicao) {
        String sql = "UPDATE EXPOSICAO SET nomeExposicao=?, status=?, tema=?, classificacaoIndicativa=?, local=?, horarioAtivo=?, dataInicio=?, dataFim=?, funcionario_codFuncionario=?, curador_codCurador=? WHERE codExposicao=?";
        save(sql, objExposicao.getNomeExposicao(), objExposicao.getStatus(), objExposicao.getTema(), objExposicao.getClassificacaoIndicativa(), objExposicao.getLocal(), objExposicao.getHorarioAtivo(), objExposicao.getDataInicio(), objExposicao.getDataFim(), objExposicao.getFuncionario_codFuncionario().getCodFuncionario(), objExposicao.getCurador_codCurador().getCodCurador(), objExposicao.getCodExposicao());
    }

    public void excluir(Exposicao objExposicao) {
        String sql = "DELETE FROM EXPOSICAO WHERE codExposicao=?";
        save(sql, objExposicao.getCodExposicao());
    }

    public List<Exposicao> buscarTodasExposicoes() {
        String sql = "SELECT * FROM EXPOSICAO";
        return buscarTodos(sql, new ExposicaoRowMapper());
    }

    public Exposicao buscarExposicaoPorId(int id) {
        String sql = "SELECT * FROM EXPOSICAO WHERE codExposicao=?";
        return buscarPorId(sql, new ExposicaoRowMapper(), id);
    }

    private static class ExposicaoRowMapper implements RowMapper<Exposicao> {

        FuncionarioDao funcionarioDao = new FuncionarioDao();
        CuradorDao curadorDao = new CuradorDao();

        @Override
        public Exposicao mapRow(ResultSet rs) throws SQLException {
            Exposicao objExposicao = new Exposicao();
            objExposicao.setCodExposicao(rs.getInt("codExposicao"));
            objExposicao.setNomeExposicao(rs.getString("nomeExposicao"));
            objExposicao.setStatus(rs.getString("status"));
            objExposicao.setTema(rs.getString("tema"));
            objExposicao.setClassificacaoIndicativa(rs.getInt("classificacaoIndicativa"));
            objExposicao.setLocal(rs.getString("local"));
            objExposicao.setHorarioAtivo(rs.getString("horarioAtivo"));
            objExposicao.setDataInicio(rs.getDate("dataInicio").toLocalDate());
            objExposicao.setDataFim(rs.getDate("dataFim").toLocalDate());
            
            objExposicao.setFuncionario_codFuncionario(funcionarioDao.buscarFuncionarioPorId(rs.getInt("funcionario_codFuncionario")));
            objExposicao.setCurador_codCurador(curadorDao.buscarCuradorPorId(rs.getInt("curador_codCurador")));

            System.out.println("Mapeando o objeto: " + objExposicao.toString());
            return objExposicao;
        }
    }
}