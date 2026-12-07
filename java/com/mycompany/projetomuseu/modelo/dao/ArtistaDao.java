package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Artista;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ArtistaDao extends GenericoDAO<Artista> {

    public void salvar(Artista objArtista) {
        String sql = "INSERT INTO ARTISTA(nomeArtista, nacionalidade, nascimento, falecimento, biografia) VALUES(?, ?, ?, ?, ?)";
        save(sql, objArtista.getNomeArtista(), objArtista.getNacionalidade(), objArtista.getNascimento(), objArtista.getFalecimento(), objArtista.getBiografia());
    }

    public void alterar(Artista objArtista) {
        String sql = "UPDATE ARTISTA SET nomeArtista=?, nacionalidade=?, nascimento=?, falecimento=?, biografia=? WHERE codArtista=?";
        save(sql, objArtista.getNomeArtista(), objArtista.getNacionalidade(), objArtista.getNascimento(), objArtista.getFalecimento(), objArtista.getBiografia(), objArtista.getCodArtista());
    }

    public void excluir(Artista objArtista) {
        String sql = "DELETE FROM ARTISTA WHERE codArtista=?";
        save(sql, objArtista.getCodArtista());
    }

    public List<Artista> buscarTodosArtistas() {
        String sql = "SELECT * FROM ARTISTA";
        return buscarTodos(sql, new ArtistaRowMapper());
    }

    public Artista buscarArtistaPorId(int id) {
        String sql = "SELECT * FROM ARTISTA WHERE codArtista=?";
        return buscarPorId(sql, new ArtistaRowMapper(), id);
    }

    private static class ArtistaRowMapper implements RowMapper<Artista> {

        @Override
        public Artista mapRow(ResultSet rs) throws SQLException {
            Artista objArtista = new Artista();
            objArtista.setCodArtista(rs.getInt("codArtista"));
            objArtista.setNomeArtista(rs.getString("nomeArtista"));
            objArtista.setNacionalidade(rs.getString("nacionalidade"));
            objArtista.setNascimento(rs.getDate("nascimento").toLocalDate());
            objArtista.setFalecimento(rs.getDate("falecimento").toLocalDate());
            objArtista.setBiografia(rs.getString("biografia"));

            System.out.println("Mapeando o objeto: " + objArtista.toString());
            return objArtista;
        }
    }
}