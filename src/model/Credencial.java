package model;

import java.util.Objects;

public class Credencial {
    private String codigoHex;

    public String getCodigoHex() {
        return codigoHex;
    }

    public void setCodigoHex(String codigoHex) {
        this.codigoHex = codigoHex;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Credencial that)) return false;
        return Objects.equals(codigoHex, that.codigoHex);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigoHex);
    }
}
