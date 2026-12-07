package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Cargo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CargoDao extends GenericoDAO<Cargo> {

    public void salvar(Cargo objCargo) {
        String sql = "INSERT INTO CARGO(nomeCargo, salarioInicial, cargaHoraria, descricao) VALUES(?, ?, ?, ?)";
        save(sql, objCargo.getNomeCargo(), objCargo.getSalarioInicial(), objCargo.getCargaHoraria(), objCargo.getDescricao());
    }

    public void alterar(Cargo objCargo) {
        String sql = "UPDATE CARGO SET nomeCargo=?, salarioInicial=?, cargaHoraria=?, descricao=? WHERE codCargo=?";
        save(sql, objCargo.getNomeCargo(), objCargo.getSalarioInicial(), objCargo.getCargaHoraria(), objCargo.getDescricao(), objCargo.getCodCargo());
    }

    public void excluir(Cargo objCargo) {
        String sql = "DELETE FROM CARGO WHERE codCargo=?";
        save(sql, objCargo.getCodCargo());
    }

    public List<Cargo> buscarTodosCargos() {
        String sql = "SELECT * FROM CARGO";
        return buscarTodos(sql, new CargoRowMapper());
    }

    public Cargo buscarCargoPorId(int id) {
        String sql = "SELECT * FROM CARGO WHERE codCargo=?";
        return buscarPorId(sql, new CargoRowMapper(), id);
    }

    private static class CargoRowMapper implements RowMapper<Cargo> {

        @Override
        public Cargo mapRow(ResultSet rs) throws SQLException {
            Cargo objCargo = new Cargo();
            objCargo.setCodCargo(rs.getInt("codCargo"));
            objCargo.setNomeCargo(rs.getString("nomeCargo"));
            objCargo.setSalarioInicial(rs.getDouble("salarioInicial"));
            objCargo.setCargaHoraria(rs.getString("cargaHoraria"));
            objCargo.setDescricao(rs.getString("descricao"));

            System.out.println("Mapeando o objeto: " + objCargo.toString());
            return objCargo;
        }
    }
}