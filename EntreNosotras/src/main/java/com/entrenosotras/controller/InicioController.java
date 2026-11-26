package com.entrenosotras.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class InicioController {
	
	@GetMapping("/")
	public String mostrarInicio(Model model) {
		
		 String titulo = "Entre Nosotras";
	     String mensaje = "Planes que nos unen";
	     String ciudad = "Utrera";

	      model.addAttribute("titulo", titulo);
	      model.addAttribute("mensaje", mensaje);
	      model.addAttribute("ciudad", ciudad);
	      
	      return "index";
	}

}
