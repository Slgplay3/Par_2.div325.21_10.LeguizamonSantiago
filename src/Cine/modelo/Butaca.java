package cine.modelo;

import java.io.Serializable;

public class Butaca implements Serializable {
    private static final long serialVersionUID = 1L;
    private int fila;
    private int numero;
    private boolean ocupada;

    public Butaca(int fila, int numero) {
        this.fila = fila;
        this.numero = numero;
        this.ocupada = false;
    }

    public int getFila() { return fila; }
    public int getNumero() { return numero; }
    public boolean isOcupada() { return ocupada; }
    public void setOcupada(boolean ocupada) { this.ocupada = ocupada; }

    @Override
    public String toString() {
        return "F"+fila+"N"+numero;
    }
}
