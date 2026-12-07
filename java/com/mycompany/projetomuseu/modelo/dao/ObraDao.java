package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Obra;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ObraDao extends GenericoDAO<Obra> {

    public void salvar(Obra objObra) {
        String sql = "INSERT INTO OBRA(nomeObra, criacao, periodoArtistico, tecnicas, descricao, cmLargura, cmAltura, cmProfundidade, kgPeso, valor, aquisicao, categoria_codCategoria, artista_codArtista) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        save(sql, objObra.getNomeObra(), objObra.getCriacao(), objObra.getPeriodoArtistico(), objObra.getTecnicas(), objObra.getDescricao(), objObra.getCmLargura(), objObra.getCmAltura(), objObra.getCmProfundidade(), objObra.getKgPeso(), objObra.getValor(), objObra.getAquisicao(), objObra.getCategoria_codCategoria().getCodCategoria(), objObra.getArtista_codArtista().getCodArtista());
    }

    public void alterar(Obra objObra) {
        String sql = "UPDATE OBRA SET nomeObra=?, criacao=?, periodoArtistico=?, tecnicas=?, descricao=?, cmLargura=?, cmAltura=?, cmProfundidade=?, kgPeso=?, valor=?, aquisicao=?, categoria_codCategoria=?, artista_codArtista=? WHERE codObra=?";
        save(sql, objObra.getNomeObra(), objObra.getCriacao(), objObra.getPeriodoArtistico(), objObra.getTecnicas(), objObra.getDescricao(), objObra.getCmLargura(), objObra.getCmAltura(), objObra.getCmProfundidade(), objObra.getKgPeso(), objObra.getValor(), objObra.getAquisicao(), objObra.getCategoria_codCategoria().getCodCategoria(), objObra.getArtista_codArtista().getCodArtista(), objObra.getCodObra());
    }

    public void excluir(Obra objObra) {
        String sql = "DELETE FROM OBRA WHERE codObra=?";
        save(sql, objObra.getCodObra());
    }

    public List<Obra> buscarTodasObras() {
        String sql = "SELECT * FROM OBRA";
        return buscarTodos(sql, new ObraRowMapper());
    }

    public Obra buscarObraPorId(int id) {
        String sql = "SELECT * FROM OBRA WHERE codObra=?";
        return buscarPorId(sql, new ObraRowMapper(), id);
    }

    private static class ObraRowMapper implements RowMapper<Obra> {

        CategoriaDao categoriaDao = new CategoriaDao();
        ArtistaDao artistaDao = new ArtistaDao();

        @Override
        public Obra mapRow(ResultSet rs) throws SQLException {
            Obra objObra = new Obra();
            objObra.setCodObra(rs.getInt("codObra"));
            objObra.setNomeObra(rs.getString("nomeObra"));
            objObra.setCriacao(rs.getDate("criacao").toLocalDate());
            objObra.setPeriodoArtistico(rs.getString("periodoArtistico"));
            objObra.setTecnicas(rs.getString("tecnicas"));
            objObra.setDescricao(rs.getString("descricao"));
            objObra.setCmLargura(rs.getDouble("cmLargura"));
            objObra.setCmAltura(rs.getDouble("cmAltura"));
            objObra.setCmProfundidade(rs.getDouble("cmProfundidade"));
            objObra.setKgPeso(rs.getDouble("kgPeso"));
            objObra.setValor(rs.getDouble("valor"));
            objObra.setAquisicao(rs.getDate("aquisicao").toLocalDate());
            
            objObra.setCategoria_codCategoria(categoriaDao.buscarCategoriaPorId(rs.getInt("categoria_codCategoria")));
            objObra.setArtista_codArtista(artistaDao.buscarArtistaPorId(rs.getInt("artista_codArtista")));

            System.out.println("Mapeando o objeto: " + objObra.toString());
            return objObra;
        }
    }
}