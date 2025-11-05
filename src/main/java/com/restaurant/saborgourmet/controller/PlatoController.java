package com.restaurant.saborgourmet.controller;

import com.restaurant.saborgourmet.model.Plato;
import com.restaurant.saborgourmet.service.PlatoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/platos")
public class PlatoController {

    @Autowired
    private PlatoService platoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("platos", platoService.listarTodos());
        return "platos/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("plato", new Plato());
        model.addAttribute("tipos", Plato.TipoPlato.values());
        return "platos/formulario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Plato plato = platoService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Plato no encontrado"));
        model.addAttribute("plato", plato);
        model.addAttribute("tipos", Plato.TipoPlato.values());
        return "platos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Plato plato,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("tipos", Plato.TipoPlato.values());
            return "platos/formulario";
        }

        platoService.guardar(plato);
        redirectAttributes.addFlashAttribute("mensaje", "Plato guardado exitosamente");
        return "redirect:/platos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        platoService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensaje", "Plato eliminado exitosamente");
        return "redirect:/platos";
    }
}
