package cine.modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Cine implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Sala> salas = new ArrayList<>();
    private List<Cliente> clientes = new ArrayList<>();
    private List<Entrada> entradas = new ArrayList<>();

    public Cine() {}

    public void agregarSala(Sala sala){ salas.add(sala); }
    public List<Sala> getSalas(){ return salas; }

    public void agregarCliente(Cliente c){ clientes.add(c); }
    public Cliente buscarClientePorEmail(String email){
        return clientes.stream()
               .filter(x -> x.getEmail().equalsIgnoreCase(email))
               .findFirst()
               .orElse(null);
    }
    public void agregarEntrada(Entrada e){
        entradas.add(e);
        e.getButaca().setOcupada(true);
    }
    public List<Entrada> getEntradas(){ return entradas; }
    
        
    public Entrada buscarEntradaPorSalaYButaca(Sala sala, Butaca butaca) {
        for (Entrada e : entradas) {
            if (e.getSala() == sala && e.getButaca() == butaca) { // comparación por instancia
                return e;
            }
        }
        return null;
    }

    
    public boolean removerEntrada(Entrada entrada) {
        if (entradas.remove(entrada)) {
            if (entrada.getButaca() != null) {
                entrada.getButaca().setOcupada(false);
            }
            return true;
        }
        return false;
    }
}
