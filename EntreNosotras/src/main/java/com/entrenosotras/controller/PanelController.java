package com.entrenosotras.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.entrenosotras.model.Usuaria;
import com.entrenosotras.service.UsuariaService;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;

@Controller
public class PanelController {
	
	private final UsuariaService usuariaService;

	public PanelController(UsuariaService usuariaService) {
		this.usuariaService = usuariaService;
	}
	
	
	@GetMapping("/panel")
	public String mostrarPanel(HttpServletRequest request,
                               Model model) {
	
	String vista= "redirect:/login";

    HttpSession session= request.getSession(false);
    
    if(session!=null) {
    	Integer id=(Integer) session.getAttribute("usuariaId");
    	
    	if(id!=null) {
    		Usuaria usuaria =usuariaService.buscarPorId(id);
    		
    		if (usuaria!= null) {
                model.addAttribute("usuaria", usuaria);
                
                model.addAttribute("interesesComunidad", usuariaService.contarIntereses());
                
                model.addAttribute("nombresIntereses", new String[]{
                        "Cultura",
                        "Café y conversación",
                        "Naturaleza",
                        "Cine",
                        "Talleres",
                        "Paseos"
                    });

                    model.addAttribute("totalUsuarias",usuariaService.getTotalUsuarias());
  
                
                vista= "panel";
            }
    		
    		}
    		
    	}
    	return vista;
    	
    }
}

	
	
	
	


