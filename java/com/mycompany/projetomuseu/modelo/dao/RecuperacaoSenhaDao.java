package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.RecuperacaoSenha;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class RecuperacaoSenhaDao extends GenericoDAO<RecuperacaoSenha> {

    public boolean salvarToken(int usuarioId, String token, LocalDateTime validade) {

        String sql = "INSERT INTO recuperacao_senha(usuario_id, token, validade, usado)VALUES (?, ?, ?, 0)";
        try (Connection con = ConnectionFactory.getInstance().getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, usuarioId);
            stmt.setString(2, token);
            stmt.setTimestamp(3, Timestamp.valueOf(validade));

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public RecuperacaoSenha buscarTokenValido(String token) {

        String sql = "SELECT id, usuario_id, token, validade, usado FROM recuperacao_senha WHERE token = ? AND usado = 0 AND validade > NOW()";
        try (Connection con = ConnectionFactory.getInstance().getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, token);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    RecuperacaoSenha recuperacao = new RecuperacaoSenha();
                    recuperacao.setId(rs.getInt("id"));
                    recuperacao.setUsuarioId(rs.getInt("usuario_id"));
                    recuperacao.setToken(rs.getString("token"));
                    recuperacao.setValidade(rs.getTimestamp("validade").toLocalDateTime());
                    recuperacao.setUsado(rs.getBoolean("usado"));

                    return recuperacao;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean invalidarToken(String token) {
        String sql = "UPDATE recuperacao_senha SET usado = 1 WHERE token = ?";
        try (Connection con = ConnectionFactory.getInstance().getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, token);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public void invalidarTokensAnteriores(int usuarioId) {
        String sql = "UPDATE recuperacao_senha SET usado = 1 WHERE usuario_id = ? AND usado = 0";
        try (Connection con = ConnectionFactory.getInstance().getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, usuarioId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
