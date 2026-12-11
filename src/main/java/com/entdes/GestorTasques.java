package com.entdes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorTasques {

    private final List<Tasca> llistaTasques = new ArrayList<>();

    public List<Tasca> llistarTasques() {
        return Collections.unmodifiableList(llistaTasques);
    }

    public boolean afegirTasca(String descripcio) {
        if (descripcio == null || descripcio.trim().isEmpty()) {
            return false;
        }
        llistaTasques.add(new Tasca(descripcio));
        return true;
    }

    public boolean completarTasca(int numero) {
        if (!numeroValid(numero)) {
            return false;
        }
        llistaTasques.get(numero - 1).setCompletada(true);
        return true;
    }

    public Tasca eliminarTasca(int numero) {
        if (!numeroValid(numero)) {
            return null;
        }
        return llistaTasques.remove(numero - 1);
    }

    public boolean canviarPrioritat(int numero, String prioritat) {
        if (!numeroValid(numero) || prioritat == null || prioritat.trim().isEmpty()) {
            return false;
        }
        llistaTasques.get(numero - 1).setPrioritat(prioritat);
        return true;
    }

    public boolean numeroValid(int numero) {
        return numero > 0 && numero <= llistaTasques.size();
    }
}
