package com.entrenosotras.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.entrenosotras.model.Usuaria;

import jakarta.servlet.http.HttpSession;

public class PerfilController {
	
	@GetMapping("/perfil")
	public String mostrarFormulario() {
		return "perfil";
	}
	
	@PostMapping("/perfil")
	public String guardarPerfil( @RequestParam String nombre, @RequestParam String descripcion, 
			HttpSession session, Model model) {
		
		String vista="redirect:/eventos";
		
		nombre=nombre.trim();
		descripcion=descripcion.trim();
		
		if(nombre.isEmpty()) {
			model.addAttribute("error", "El campo nombre no puede quedar vacío");
			vista="perfil";
		}else {
			Usuaria usuaria=new Usuaria(nombre, descripcion);
			session.setAttribute("usuaria", usuaria);
		}
		
		return vista;
		
	}

}
