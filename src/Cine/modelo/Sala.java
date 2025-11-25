package cine.modelo;

import java.io.Serializable;
import java.util.Arrays;

public class Sala implements Serializable {
    private static final long serialVersionUID = 1L;
    private int numero;
    private String pelicula;
    private Butaca[][] butacas; 

    public Sala(int numero, String pelicula, int filas, int columnas) {
        this.numero = numero;
        this.pelicula = pelicula;
        this.butacas = new Butaca[filas][columnas];
        for (int f=0; f<filas; f++){
            for (int c=0; c<columnas; c++){
                butacas[f][c] = new Butaca(f+1, c+1);
            }
        }
    }

    public int getNumero(){ return numero; }
    public String getPelicula(){ return pelicula; }
    public Butaca[][] getButacas(){ return butacas; }

    public Butaca getButaca(int fila, int numeroButaca){
        return butacas[fila-1][numeroButaca-1];
    }

    public int filas(){ return butacas.length; }
    public int columnas(){ return butacas[0].length; }

    @Override
    public String toString(){
        return "Sala " + numero + " - " + pelicula;
    }
}
