package com.entdes;

public class Tasca {
    private String descripcio;
    private boolean completada;
    private String prioritat;

    public Tasca(String descripcio) {
        this.descripcio = descripcio;
        this.completada = false;
        this.prioritat = "Mitjana";
    }

    public String getDescripcio() {
        return descripcio;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    public String getPrioritat() {
        return prioritat;
    }

    public void setPrioritat(String prioritat) {
        this.prioritat = prioritat;
    }

    @Override
    public String toString() {
        String estat = completada ? "[X]" : "[ ]";
        return estat + " " + descripcio;
    }
}
