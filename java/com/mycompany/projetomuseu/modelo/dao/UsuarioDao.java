package com.mycompany.projetomuseu.modelo.dao;

import com.mycompany.projetomuseu.modelo.entidade.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.mindrot.jbcrypt.BCrypt;

public class UsuarioDao extends GenericoDAO<Usuario> {

    public Usuario buscarUsuarioPorNomeUsuario(String nomeUsuario) {
        String sql = "SELECT id, nomeusuario, senhahash, email FROM usuario WHERE nomeusuario = ?";
        try (Connection con = ConnectionFactory.getInstance().getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, nomeUsuario);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setUsuario(rs.getString("nomeusuario"));
                    usuario.setSenhaHash(rs.getString("senhahash"));
                    usuario.setEmail(rs.getString("email"));

                    return usuario;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        String sql = "SELECT id, nomeusuario, senhahash, email FROM usuario WHERE email = ?";
        try (Connection con = ConnectionFactory.getInstance().getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setUsuario(rs.getString("nomeusuario"));
                    usuario.setSenhaHash(rs.getString("senhahash"));
                    usuario.setEmail(rs.getString("email"));

                    return usuario;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean nomeUsuarioExiste(String nomeUsuario) {
        String sql = "SELECT id FROM usuario WHERE nomeusuario = ?";
        try (Connection con = ConnectionFactory.getInstance().getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, nomeUsuario);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean emailExiste(String email) {
        String sql = "SELECT id FROM usuario WHERE email = ?";
        try (Connection con = ConnectionFactory.getInstance().getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean registrarUsuario(String nomeUsuario, String senhaSimples, String email) {
        String senhaHash = BCrypt.hashpw(senhaSimples, BCrypt.gensalt());
        String sql = "INSERT INTO usuario (nomeusuario, senhahash, email)VALUES (?, ?, ?)";
        try (Connection con = ConnectionFactory.getInstance().getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, nomeUsuario);
            stmt.setString(2, senhaHash);
            stmt.setString(3, email);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean atualizarSenha(int idUsuario, String novaSenha) {
        String novoHash = BCrypt.hashpw(novaSenha, BCrypt.gensalt());
        String sql = "UPDATE usuario SET senhahash = ? WHERE id = ?";
        try (Connection con = ConnectionFactory.getInstance().getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, novoHash);
            stmt.setInt(2, idUsuario);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
