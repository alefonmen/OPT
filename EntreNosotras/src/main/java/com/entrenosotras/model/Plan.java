
package com.entrenosotras.model;

import java.time.LocalDate;

public class Plan extends Actividad {

    private Usuaria creadora;
    private String puntoEncuentro;

    public Plan(int id, String titulo, String descripcion,
                String lugar, String categoria, LocalDate fecha,
                Usuaria creadora, String puntoEncuentro) {

        super(id, titulo, descripcion, lugar, categoria, fecha);

        this.creadora = creadora;
        this.puntoEncuentro = puntoEncuentro;
    }

    public Usuaria getCreadora() {
        return creadora;
    }

    public void setCreadora(Usuaria creadora) {
        this.creadora = creadora;
    }

    public String getPuntoEncuentro() {
        return puntoEncuentro;
    }

    public void setPuntoEncuentro(String puntoEncuentro) {
        this.puntoEncuentro = puntoEncuentro;
    }
}
