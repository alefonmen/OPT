package com.entrenosotras.controller;

import java.net.http.HttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.entrenosotras.model.Usuaria;
import com.entrenosotras.service.UsuariaService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	
	private final UsuariaService usuariaService;

	public LoginController(UsuariaService usuariaService) {
		
		this.usuariaService = usuariaService;
	}
	
	@GetMapping("/login")
	public String mostrarLogin() {
		return "login";
		
	}
	
	@PostMapping("/login")
	public String IniciarSesion(
			@RequestParam String email,
			@RequestParam String password,
			HttpServletRequest request,
			Model model) {
		
		String vista="login";
		
		Usuaria usuaria=usuariaService.autenticar(email, password);
			if(usuaria==null) {
				model.addAttribute( "error", "Correo o contraseña incorrectos");
			}else {
				
				HttpSession anterior=request.getSession(false);
				if (anterior != null) {
	                anterior.invalidate();
   
	            }
	            HttpSession session= request.getSession(true);
	            session.setAttribute("usuariaId", usuaria.getId());
	            
	            vista="redirect:/panel";
	
			}
			return vista;
		}
	
	@PostMapping("/logout")
	public String cerrarSesion(HttpServletRequest request) {
		
		HttpSession session=request.getSession(false);
		
		if(session!=null) {
			session.invalidate();
			
		}
		
		
		return "redirect:/login";

	}
			
			
	
			
	
	
	
	

}
