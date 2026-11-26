package com.entrenosotras.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;

import com.entrenosotras.model.Usuaria;
import com.entrenosotras.service.UsuariaService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;




@Controller
public class RegistroController {
	
	private final UsuariaService usuariaService;

	public RegistroController(UsuariaService usuariaService) {
		this.usuariaService = usuariaService;
	}
	
	@GetMapping("/registro")
	public String mostrarRegistro() {
		return "registro";
		
	}
	
	@PostMapping("/registro")
	public String registrarUsuaria(
			@RequestParam String nombre, 
			@RequestParam String email,
			@RequestParam String password,
			@RequestParam (defaultValue = "") String descripcion,
			@RequestParam (defaultValue = "") String franjaEdad,
			@RequestParam(required = false) List<String> intereses,
			HttpServletRequest request,
			RedirectAttributes redirectAttributes, 
			Model model) {
		
		String vista="redirect:/panel";
		
		try {
			
			Usuaria nueva=usuariaService.registrar(nombre, email, 
					password, descripcion,franjaEdad,intereses);
			
			HttpSession anterior=request.getSession(false);
			
			if (anterior != null) {
	            anterior.invalidate();
	        }
			
			HttpSession session=request.getSession(true);
			session.setAttribute("usuariaId", nueva.getId());
			
			 redirectAttributes.addFlashAttribute(
			            "mensaje", "¡Tu cuenta se ha creado correctamente!"
			        );
	
		}catch (IllegalArgumentException e) {
			
			model.addAttribute("error", e.getMessage());
			model.addAttribute("nombre", nombre);
			model.addAttribute("email", email);
			model.addAttribute("descripcion", descripcion);
			model.addAttribute("franjaEdad", franjaEdad);
	        model.addAttribute("intereses", intereses);
			
			vista="registro";
	
		}
		return vista;
		
	}
	
	
	
	

}
