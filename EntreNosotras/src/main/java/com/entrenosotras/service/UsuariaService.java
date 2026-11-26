package com.entrenosotras.service;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.entrenosotras.model.Usuaria;

@Service
public class UsuariaService {
	
	private final ArrayList<Usuaria> usuarias;
	private final BCryptPasswordEncoder encoder;
	
	
	public UsuariaService() {
		usuarias = new ArrayList<>();
		encoder = new BCryptPasswordEncoder();
	}
	
	
	public Usuaria buscarPorEmail(String email) {
		Usuaria encontrada= null;
		if(email!=null) {
			email=email.trim();
			
			int i=0;
			while(i<usuarias.size() && encontrada==null) {
				
				Usuaria usuaria=usuarias.get(i);
				if(usuaria.getEmail()!=null 
						&& usuaria.getEmail().equalsIgnoreCase(email)) {
					encontrada=usuaria;
				}
				i++;	
			}
		}
		return encontrada;
		
	}
	
	public Usuaria buscarPorId(int id) {
		Usuaria encontrada= null;
		int i=0;
		while(i<usuarias.size() && encontrada==null) {
			Usuaria usuaria=usuarias.get(i);
				if(usuaria.getId()==id){
					encontrada=usuaria;
				}
				
				i++;
					
		}
		return encontrada;
	}
		
	public Usuaria registrar(String nombre, String email,
	                        String password, String descripcion) {

	    if(nombre== null || email== null ||
	        password == null || descripcion == null) {
	
	        throw new IllegalArgumentException(
	            "Complete los campos obligatorios"
	        );
	    }
	
	    nombre = nombre.trim();
	    email = email.trim().toLowerCase(Locale.ROOT);
	    descripcion = descripcion.trim();
	
	    if (nombre.isEmpty() || email.isEmpty()) {
	        throw new IllegalArgumentException(
	            "El nombre y el correo son obligatorios"
	        );
	    }
	
	    if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
	        throw new IllegalArgumentException(
	            "El correo electrónico no es válido"
	        );
	    }
	
	    if (password.length() < 8 ||
	        password.getBytes(StandardCharsets.UTF_8).length > 72) {
	
	        throw new IllegalArgumentException(
	            "La contraseña debe tener al menos 8 caracteres " +
	            "y no superar 72 bytes"
	        );
	    }
	
	    if (buscarPorEmail(email) != null) {
	        throw new IllegalArgumentException(
	            "Este correo ya está registrado"
	        );
	    }

	    String hash = encoder.encode(password);
	
	    Usuaria nueva= new Usuaria(
	        nombre, email, hash, descripcion);
	
	    usuarias.add(nueva);
	
	    return nueva;
	}
	
	
	
	public Usuaria registrar(String nombre, String email,
            String password, String descripcion,
            String franjaEdad, List<String> intereses) {
		if (franjaEdad == null) {
	        franjaEdad = "";
	    }

	    Set<String> edadesValidas = Set.of(
	        "", "18-29", "30-44", "45-59", "60+"
	    );

	    if (!edadesValidas.contains(franjaEdad)) {
	        throw new IllegalArgumentException(
	            "Franja de edad no válida"
	        );
	    }

	    Set<String> interesesValidos = Set.of(
	        "Cultura",
	        "Café y conversación",
	        "Naturaleza",
	        "Cine",
	        "Talleres",
	        "Paseos"
	    );

	    if (intereses != null) {
	        for (String interes : intereses) {

	            if (!interesesValidos.contains(interes)) {
	                throw new IllegalArgumentException(
	                    "El interes seleccionado no es valido"
	                );
	            }
	        }
	    }

	    Usuaria nueva= registrar(nombre, email, password, descripcion);

	    nueva.setFranjaEdad(franjaEdad);

	    if (intereses!= null) {
	        for (String interes : intereses) {
	            nueva.addInteres(interes);
	        }
	    }

	    return nueva;
	}
		
	
	
	
	
	public Usuaria autenticar(String email, String password) {
		Usuaria encontrada=null;
		
		if(email!=null && password !=null) {
			Usuaria usuaria=buscarPorEmail(email);
			
			if(usuaria !=null && encoder.matches(password, usuaria.getPassword())) {
				encontrada=usuaria;
			}
			
		}
		return encontrada;
	}
	
	
	public int [][] contarIntereses(){
		
		String[] categorias= {
				"Cultura",
		        "Café y conversación",
		        "Naturaleza",
		        "Cine",
		        "Talleres",
		        "Paseos"		
		};
		
		
		int[][] matriz=new int [categorias.length][2];
		
		for(Usuaria usuaria:usuarias) {
			
			for(int i=0;i<categorias.length; i++) {
				
				if(usuaria.getIntereses().contains(categorias[i])) {
					matriz[i][0]++;
				}else {
					matriz[i][1]++;
				}
				
			}
		}
		
		return matriz;
		
	}
		
		
		public int getTotalUsuarias() {
			return usuarias.size();
		}

		
	}
		
	
	
	
	
