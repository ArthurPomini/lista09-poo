package model;

import java.util.Objects;

public class Usuario {
    private String nome;
    private String email;
    private boolean ativo;

    public static final String nomePlataforma = "JavaFlix";
    private static int totalUsuarios = 0;

    public Usuario(String nome, String email, boolean ativo) {
        this.nome = nome;
        this.email = email;
        this.ativo = ativo;
        totalUsuarios++;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public static int getTotalUsuarios() {
        return totalUsuarios;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Usuario usuario)) return false;
        return Objects.equals(email, usuario.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(email);
    }

    @Override
    public String toString() {
        return "Usuario: " +
                nome + " | " +
                "Contato: " +
                email + " | " +
                "Ativo: " +
                ativo;
    }
}
