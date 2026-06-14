package com.fitbelly.controller;

import com.fitbelly.model.Encuesta;
import com.fitbelly.service.EncuestaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/encuesta")
public class EncuestaController {

    @Autowired
    private EncuestaService encuestaService;

    @GetMapping
    public String mostrarFormulario(Model model) {
        model.addAttribute("encuesta", new Encuesta());
        return "encuesta";
    }

    @PostMapping
    public String procesarFormulario(@ModelAttribute("encuesta") Encuesta encuesta) {
        encuestaService.guardarEncuesta(encuesta);
        return "redirect:/encuesta/gracias";
    }

    @GetMapping("/gracias")
    public String mostrarGracias() {
        return "gracias";
    }
}