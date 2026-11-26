package com.entrenosotras.service;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.entrenosotras.model.Actividad;
import com.entrenosotras.model.Evento;
import com.entrenosotras.model.Plan;
import com.entrenosotras.model.Usuaria;

@Service
public class ActividadService {

    private ArrayList<Actividad> actividades;

    public ActividadService() {

        actividades = new ArrayList<>();

        Usuaria maria = new Usuaria(
            "María", "Me gusta el teatro"
        );

        Usuaria ana = new Usuaria(
            "Ana", "Me gusta el cine"
        );

        Usuaria lucia = new Usuaria(
            "Lucía", "Me gusta conocer gente"
        );

        Evento teatro = new Evento(
            1,
            "Tarde de teatro",
            "Ir juntas al teatro",
            "Teatro Enrique de la Cuadra",
            "Teatro",
            LocalDate.of(2026, 11, 25),
            "Ayuntamiento de Utrera",
            ""
        );

        Plan cafe = new Plan(
            2,
            "Café entre amigas",
            "Tomar café y charlar",
            "Centro de Utrera",
            "Cafés",
            LocalDate.of(2026, 11, 28),
            lucia,
            "Plaza del Altozano"
        );

        teatro.addParticipante(maria);
        teatro.addParticipante(ana);

        cafe.addParticipante(lucia);

        actividades.add(teatro);
        actividades.add(cafe);
    }

    public ArrayList<Actividad> getActividades() {
    	
    	ArrayList<Actividad> lista = new ArrayList<>(actividades);
        
    	lista.sort((a,b)-> a.getFecha().compareTo(b.getFecha()));
        
    	return lista;
    }
    

	public Actividad buscarPorId(int id) {
	
	    Actividad encontrada = null;
	
	    for (Actividad actividad : actividades) {
	    	if (actividad.getId() == id) {
	            encontrada= actividad;
	        }
	    }
	
	    return encontrada;
	}
	
	public boolean inscribir (int actividadId, Usuaria usuaria) {
		boolean inscrita=false;
		Actividad actividad= buscarPorId(actividadId);
		
		if(actividad!=null && usuaria !=null) {
			inscrita=actividad.addParticipante(usuaria);
		}
		
		return inscrita;
		
	}
	
	
	public Plan crearPlan(String titulo,String descripcion,
	        String lugar,LocalDate fecha,
	        String puntoEncuentro, Usuaria creadora) {
		
		if(titulo==null || titulo.isBlank() 
				|| lugar==null || lugar.isBlank()
				|| fecha == null || creadora == null) {
			
			throw new IllegalArgumentException(
		            "Debes completar los campos obligatorios."
		        );
		}
			
		if(fecha.isBefore(LocalDate.now())) {
			throw new IllegalArgumentException(
					"La fecha no puede ser anterior a hoy.");
			}
		
		int nuevoId=1;
		
		for(Actividad actividad:actividades) {
			if(actividad.getId()>=nuevoId) {
				nuevoId=actividad.getId()+1;
			}
		}
		
		 Plan plan= new Plan(nuevoId, titulo.trim(),
			        descripcion== null ? "" : descripcion.trim(),
			        lugar.trim(),"Planes", fecha, creadora,
			        puntoEncuentro == null ? "" : puntoEncuentro.trim()
			    );

			    actividades.add(plan);
			    plan.addParticipante(creadora);
	
		return plan;
		
	}
	
	
	
	
	}
	

    

