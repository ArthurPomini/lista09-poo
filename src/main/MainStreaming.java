package main;

import model.*;

public class MainStreaming {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Arthur", "arthur@email.com", true);

        Video v1 = new Video("Renan vs Flavio", 120);
        Video v2 = new Video("Renan vs Lula", -45);

        System.out.println(usuario.toString());
        System.out.println(v2.getDuracaoMinutos());
    }
}