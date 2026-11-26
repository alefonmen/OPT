
package com.entrenosotras.controller;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.Set;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.entrenosotras.model.Actividad;
import com.entrenosotras.model.Evento;
import com.entrenosotras.model.Plan;
import com.entrenosotras.model.Usuaria;
import com.entrenosotras.service.ActividadService;
import com.entrenosotras.service.UsuariaService;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.CookieValue;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;


@Controller
public class ActividadController {
	
	private final UsuariaService usuariaService;
	private final ActividadService actividadService;
	
	
    public ActividadController(ActividadService actividadService, UsuariaService usuariaService){
   
		this.actividadService = actividadService;
		this.usuariaService = usuariaService;
	}


    @GetMapping("/eventos")
    public String mostrarEventos(
            Model model,
            HttpSession session,
            @RequestParam(required = false) String categoria,
            @CookieValue(value = "ultimaCategoria", required = false)
            String ultimaCategoria,
            HttpServletResponse response) {

        
        Integer usuariaId= (Integer) session.getAttribute("usuariaId");

        if(usuariaId== null) {
            return "redirect:/login";
        }

        Usuaria usuaria = usuariaService.buscarPorId(usuariaId);

        if(usuaria== null){
            return "redirect:/login";
        }

        
        String categoriaActiva = "Todos";

        if(categoria != null){
            categoriaActiva = categoria;
        }else if (ultimaCategoria != null) {
            categoriaActiva = ultimaCategoria;
        }

      
        Set<String> categoriasValidas = Set.of(
                "Todos",
                "Cultura",
                "Cafes",
                "Paseos",
                "Talleres",
                "Bienestar",
                "Teatro"
        );

        if (!categoriasValidas.contains(categoriaActiva)) {
            categoriaActiva = "Todos";
        }

        // 4. Guardar o eliminar la cookie
        if (categoria != null) {

            Cookie cookie = new Cookie("ultimaCategoria", categoriaActiva);

            cookie.setPath("/");

            if (categoriaActiva.equals("Todos")) {
                cookie.setMaxAge(0); // Eliminar cookie
            } else {
                cookie.setMaxAge(7 * 24 * 60 * 60);
            }

            cookie.setHttpOnly(true);
            response.addCookie(cookie);
        }

       
        ArrayList<Actividad> actividades = actividadService.getActividades();

        
        ArrayList<Actividad> filtradas = new ArrayList<>();

        for (Actividad actividad : actividades) {

            String categoriaActividad = actividad.getCategoria();

            String categoriaBuscada = categoriaActiva;

            if (categoriaActiva.equals("Cafes")) {
                categoriaBuscada = "Cafés";
            }

            if (categoriaActiva.equals("Todos")
                    || categoriaActividad.equals(categoriaBuscada)) {

                filtradas.add(actividad);
            }
        }

        ArrayList<Integer> inscripcionesUsuaria=new ArrayList<>();

        for (Actividad actividad : actividades) {

            for (Usuaria participante : actividad.getParticipantes()) {

                if (participante.getId() == usuariaId) {
                    inscripcionesUsuaria.add(actividad.getId());
                    break;
                }
            }
        }

        model.addAttribute("actividades", filtradas);
        model.addAttribute("usuariaId", usuariaId);
        model.addAttribute("inscripcionesUsuaria", inscripcionesUsuaria);
        model.addAttribute("categoriaActiva", categoriaActiva);

        return "eventos";
    }

	
	
	@GetMapping("/eventos/{id}")
	public String mostrarDetalle(@PathVariable int id, Model model) {
		Actividad actividad=actividadService.buscarPorId(id);
		String vista="detalle";
		
		if(actividad==null) {
			vista="redirect:/eventos";	
		}else {
			model.addAttribute("actividad", actividad);
		}
			
		return vista;
		
	}
	
	@PostMapping("/eventos/{id}/inscribir")
	public String inscribir(@PathVariable int id,
			HttpSession session,
			RedirectAttributes redirecAtributes) {
		
		String vista = "redirect:/eventos";
		
		Integer usuariaId=(Integer)session.getAttribute("usuariaId");
		
		if(usuariaId==null) {
			vista="redirect:/login";
		}else {
			
			Usuaria usuaria=usuariaService.buscarPorId(usuariaId);
			
			if(usuaria==null) {
				vista="redirect:/login";
				
			}else if (actividadService.buscarPorId(id)==null) {
				vista="redirect:/eventos";
				
			}else {
	            boolean inscrita = actividadService.inscribir(id, usuaria);
	            
	            if(inscrita) {
	            	redirecAtributes.addFlashAttribute("mensaje", "Te has inscrito correctamente");
	            }else {
	            	redirecAtributes.addFlashAttribute( "mensaje", "Ya estás inscrita en esta actividad");
	            	
	            }

			}
			
		}
		
		
		return vista;
		
	}
	
	
	
}
