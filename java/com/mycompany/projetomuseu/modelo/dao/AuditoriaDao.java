package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Auditoria;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AuditoriaDao extends GenericoDAO<Auditoria> {

    public List<Auditoria> buscarTodasAuditorias() {
        String sql = "SELECT * FROM AUDITORIA ORDER BY codAuditoria DESC";
        return buscarTodos(sql, new AuditoriaRowMapper());
    }

    public Auditoria buscarAuditoriaPorId(int id) {
        String sql = "SELECT * FROM AUDITORIA WHERE codAuditoria=?";
        return buscarPorId(sql, new AuditoriaRowMapper(), id);
    }

    private static class AuditoriaRowMapper implements RowMapper<Auditoria> {

        @Override
        public Auditoria mapRow(ResultSet rs) throws SQLException {
            Auditoria objAuditoria = new Auditoria();
            objAuditoria.setCodAuditoria(rs.getInt("codAuditoria"));
            objAuditoria.setTabela(rs.getString("tabela"));
            objAuditoria.setAcao(rs.getString("acao"));
            
            if (rs.getTimestamp("dataHora") != null) {
                objAuditoria.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());
            }
            
            objAuditoria.setUsuario(rs.getString("usuario"));

            System.out.println("Mapeando o objeto: " + objAuditoria.toString());
            return objAuditoria;
        }
    }
}