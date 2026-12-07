package com.mycompany.projetomuseu.modelo.entidade;

public class Usuario {

    private Integer id;
    private String usuario;
    private String senhaHash;
    private String email;

    public Usuario() {
    }

    public Usuario(String usuario, String senhaHash) {
        this.usuario = usuario;
        this.senhaHash = senhaHash;
    }

    public Usuario(Integer id, String usuario, String senhaHash, String email) {
        this.id = id;
        this.usuario = usuario;
        this.senhaHash = senhaHash;
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public void setSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
