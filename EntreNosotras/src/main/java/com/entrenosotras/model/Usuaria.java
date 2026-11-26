
package com.entrenosotras.model;

import java.util.ArrayList;

public class Usuaria {

 
    private static int contador= 1;


    private int id;
    private String nombre;
    private String email;
    private String password; 
    private String franjaEdad;
    private String descripcion;
    
    private ArrayList<String> intereses = new ArrayList<>();

    public Usuaria(String nombre, String descripcion) {
    	this.id = contador++;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
    
    

   //Para registro de usuarias
    public Usuaria(String nombre, String email, String password, String descripcion) {
		super();
		this.id = contador++;
		this.nombre = nombre;
		this.email = email;
		this.password = password;
		this.descripcion = descripcion;
	}
    

	public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
    
    

    public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}
	

	public String getFranjaEdad() {
	    return franjaEdad;
	}
	
	public void setFranjaEdad(String franjaEdad) {
	    this.franjaEdad = franjaEdad;
	}




	public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public ArrayList<String> getIntereses() {
        return new ArrayList<>(intereses);
    }

    
    public boolean addInteres(String interes) {
    	boolean anadido= false;

        if(interes!=null) {
        	interes= interes.trim();

            if (!interes.isEmpty() && !intereses.contains(interes)) {
                anadido = intereses.add(interes);
            }
        }

        return anadido;
    }


    public boolean removeInteres(String interes) {
    	boolean eliminado= false;

        if (interes != null) {

            interes = interes.trim();

            if (!interes.isEmpty()) {
                eliminado= intereses.remove(interes);
            }
        }

        return eliminado;
    }
}
