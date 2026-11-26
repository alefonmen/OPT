
package com.entrenosotras.controller;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.entrenosotras.model.Usuaria;
import com.entrenosotras.service.ActividadService;
import com.entrenosotras.service.UsuariaService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class PlanController {

    private final ActividadService actividadService;
    private final UsuariaService usuariaService;

    public PlanController(
            ActividadService actividadService,
            UsuariaService usuariaService) {

        this.actividadService = actividadService;
        this.usuariaService = usuariaService;
    }

    @GetMapping("/planes/nuevo")
    public String mostrarFormulario(
            HttpServletRequest request,
            Model model) {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("usuariaId") == null) {

            return "redirect:/login";
        }

        model.addAttribute("fechaMinima", LocalDate.now());

        return "crear-plan";
    }

    @PostMapping("/planes/nuevo")
    public String guardarPlan(

            @RequestParam String titulo,
            @RequestParam(defaultValue = "") String descripcion,
            @RequestParam String lugar,
            @RequestParam String fecha,
            @RequestParam(defaultValue = "") String puntoEncuentro,

            HttpServletRequest request,
            Model model) {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("usuariaId") == null) {

            return "redirect:/login";
        }

        Integer id = (Integer) session.getAttribute("usuariaId");

        Usuaria creadora = usuariaService.buscarPorId(id);

        if (creadora == null) {
            return "redirect:/login";
        }

        model.addAttribute("titulo", titulo);
        model.addAttribute("descripcion", descripcion);
        model.addAttribute("lugar", lugar);
        model.addAttribute("fecha", fecha);
        model.addAttribute("puntoEncuentro", puntoEncuentro);
        model.addAttribute("fechaMinima", LocalDate.now());

        LocalDate fechaPlan;

        try {

            fechaPlan = LocalDate.parse(fecha);

        } catch (DateTimeParseException | NullPointerException e) {

            model.addAttribute("error",
                    "Introduce una fecha válida.");

            return "crear-plan";
        }

        if (fechaPlan.isBefore(LocalDate.now())) {

            model.addAttribute("error",
                    "No puedes crear un plan con una fecha pasada.");

            return "crear-plan";
        }


        try {

            actividadService.crearPlan(
                    titulo,
                    descripcion,
                    lugar,
                    fechaPlan,
                    puntoEncuentro,
                    creadora
            );

            return "redirect:/eventos";

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());

            return "crear-plan";
        }
    }
}
