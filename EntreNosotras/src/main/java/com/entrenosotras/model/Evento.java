
package com.entrenosotras.model;

import java.time.LocalDate;

public class Evento extends Actividad {

    private String organizador;
    private String enlaceEntradas;

    public Evento(int id, String titulo, String descripcion,
                  String lugar, String categoria, LocalDate fecha,
                  String organizador, String enlaceEntradas) {

        super(id, titulo, descripcion, lugar, categoria, fecha);

        this.organizador = organizador;
        this.enlaceEntradas = enlaceEntradas;
    }

	public String getOrganizador() {
		return organizador;
	}

	public void setOrganizador(String organizador) {
		this.organizador = organizador;
	}

	public String getEnlaceEntradas() {
		return enlaceEntradas;
	}

	public void setEnlaceEntradas(String enlaceEntradas) {
		this.enlaceEntradas = enlaceEntradas;
	}
    
    
    
}
