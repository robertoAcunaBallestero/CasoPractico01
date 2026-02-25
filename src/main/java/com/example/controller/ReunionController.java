package com.example.controller;

import com.example.domain.Reunion;
import com.example.service.ReunionService;
import com.example.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reunion")
public class ReunionController {

    private final ReunionService reunionService;
    private final SalaService salaService;

    public ReunionController(ReunionService reunionService, SalaService salaService) {
        this.reunionService = reunionService;
        this.salaService = salaService;
    }

  
    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("reuniones", reunionService.listar());
        model.addAttribute("salas", salaService.listar());   
        model.addAttribute("reunion", new Reunion());        
        return "reunion/listado";
    }

    
    @PostMapping("/guardar")
    public String guardar(@Valid Reunion reunion,
                          BindingResult br,
                          RedirectAttributes ra) {

        if (br.hasErrors()) {
            ra.addFlashAttribute("error", "Revise los datos: título, fecha, hora y sala son obligatorios.");
            return "redirect:/reunion/listado";
        }

        boolean ok = reunionService.guardar(reunion);
        if (!ok) {
            ra.addFlashAttribute("error", "No se pudo registrar: la sala seleccionada no existe.");
            return "redirect:/reunion/listado";
        }

        ra.addFlashAttribute("exito", "Reunión registrada correctamente.");
        return "redirect:/reunion/listado";
    }

    
    @GetMapping("/modificar/{id}")
    public String modificar(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Reunion reunion = reunionService.buscarPorId(id);
        if (reunion == null) {
            ra.addFlashAttribute("error", "Reunión no encontrada.");
            return "redirect:/reunion/listado";
        }

        model.addAttribute("reunion", reunion);
        model.addAttribute("salas", salaService.listar());
        return "reunion/modifica";
    }

  
    @PostMapping("/actualizar")
    public String actualizar(@Valid Reunion reunion,
                             BindingResult br,
                             RedirectAttributes ra) {

        if (br.hasErrors()) {
            ra.addFlashAttribute("error", "Revise los datos de la reunión.");
            return "redirect:/reunion/modificar/" + reunion.getId();
        }

        boolean ok = reunionService.actualizar(reunion);
        if (!ok) {
            ra.addFlashAttribute("error", "No se pudo actualizar: sala inválida o reunión no existe.");
            return "redirect:/reunion/modificar/" + reunion.getId();
        }

        ra.addFlashAttribute("exito", "Reunión actualizada correctamente.");
        return "redirect:/reunion/listado";
    }

 
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Long id, RedirectAttributes ra) {

        boolean ok = reunionService.eliminar(id);
        if (!ok) {
            ra.addFlashAttribute("error", "No se pudo eliminar la reunión.");
            return "redirect:/reunion/listado";
        }

        ra.addFlashAttribute("exito", "Reunión eliminada correctamente.");
        return "redirect:/reunion/listado";
    }
}