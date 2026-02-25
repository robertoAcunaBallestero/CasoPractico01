package com.example.controller;

import com.example.domain.Sala;
import com.example.service.ReunionService;
import com.example.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/sala")
public class SalaController {

    private final SalaService salaService;
    private final ReunionService reunionService;

    public SalaController(SalaService salaService, ReunionService reunionService) {
        this.salaService = salaService;
        this.reunionService = reunionService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("salas", salaService.listar());
        model.addAttribute("sala", new Sala());
        return "sala/listado";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid Sala sala,
                          BindingResult br,
                          Model model,
                          RedirectAttributes ra) {

        if (br.hasErrors()) {
            model.addAttribute("salas", salaService.listar());
            return "sala/listado";
        }

        salaService.guardar(sala);
        ra.addFlashAttribute("exito", "Sala registrada correctamente.");
        return "redirect:/sala/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Sala sala = salaService.buscarPorId(id);
        if (sala == null) {
            ra.addFlashAttribute("error", "Sala no encontrada.");
            return "redirect:/sala/listado";
        }
        model.addAttribute("sala", sala);
        return "sala/modifica";
    }

    @PostMapping("/actualizar")
    public String actualizar(@Valid Sala sala,
                             BindingResult br,
                             Model model,
                             RedirectAttributes ra) {

        if (br.hasErrors()) {
            model.addAttribute("sala", sala);
            return "sala/modifica";
        }

        salaService.actualizar(sala);
        ra.addFlashAttribute("exito", "Sala actualizada correctamente.");
        return "redirect:/sala/listado";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Long id, RedirectAttributes ra) {

        if (reunionService.existeReunionParaSala(id)) {
            ra.addFlashAttribute("error", "No se puede eliminar: la sala tiene reuniones registradas.");
            return "redirect:/sala/listado";
        }

        boolean ok = salaService.eliminar(id);
        if (!ok) {
            ra.addFlashAttribute("error", "No se pudo eliminar la sala.");
            return "redirect:/sala/listado";
        }

        ra.addFlashAttribute("exito", "Sala eliminada correctamente.");
        return "redirect:/sala/listado";
    }
}
