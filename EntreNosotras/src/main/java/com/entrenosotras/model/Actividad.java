
package com.entrenosotras.model;

import java.time.LocalDate;
import java.util.ArrayList;

import com.entrenosotras.interfaces.Inscribible;

public class Actividad implements Inscribible {

    private int id;
    private String titulo;
    private String descripcion;
    private String lugar;
    private String categoria;
    private LocalDate fecha;

    private ArrayList<Usuaria> participantes = new ArrayList<>();

    // Constructor
    public Actividad(int id, String titulo, String descripcion,
                     String lugar, String categoria, LocalDate fecha) {

        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.lugar = lugar;
        this.categoria = categoria;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }


    @Override
    public boolean addParticipante(Usuaria usuaria) {

        boolean anadido = false;
        boolean existe = false;

        if (usuaria != null) {

            for (Usuaria participante : participantes) {

                if (participante.getId()==usuaria.getId()) {
                    existe= true;
                }
            }

            if (!existe) {
                anadido = participantes.add(usuaria);
            }
        }

        return anadido;
    }

    @Override
    public boolean removeParticipante(Usuaria usuaria) {

        boolean eliminado= false;

        if (usuaria != null) {

            for (int i = 0; i < participantes.size() && !eliminado; i++) {

                if (participantes.get(i).getId()== usuaria.getId()) {
                    participantes.remove(i);
                    eliminado= true;
                }
            }
        }

        return eliminado;
    }

 
    @Override
    public int getNumeroParticipantes() {
        return participantes.size();
    }

    public ArrayList<Usuaria> getParticipantes() {
        return new ArrayList<>(participantes);
    }
}
