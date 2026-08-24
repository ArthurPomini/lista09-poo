package main;

import model.*;

public class MainMemoria {
    public static void main(String[] args) {
        Usuario u1 = new Usuario("Zezinho", "ze@email.com", false);
        Usuario u2 = new Usuario("Hacker", "ze@email.com", true);

        if (u1.equals(u2)) {
            System.out.println("Usuarios iguais!");
        }

        System.out.println(Usuario.nomePlataforma);
        System.out.println(Usuario.getTotalUsuarios());
    }
}