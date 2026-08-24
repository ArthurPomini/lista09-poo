package main;

import model.*;

public class MainSeguranca {
    public static void main(String[] args) {
        Sede sede = new Sede();
        Credencial c = new Credencial();
        c.setCodigoHex("123");

        sede.registrarPassagemCatraca(c);
        sede.registrarPassagemCatraca(c);

        sede.autorizarEntradaCofre(c);
        sede.autorizarEntradaCofre(c);

        sede.estacionarVeiculo("A123", 0);
        sede.estacionarVeiculo("A123", 1);
        sede.estacionarVeiculo("A123", 2);
        sede.estacionarVeiculo("A123", 3);
    }
}
