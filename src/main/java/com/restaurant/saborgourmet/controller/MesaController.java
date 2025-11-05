package com.restaurant.saborgourmet.controller;

import com.restaurant.saborgourmet.model.Mesa;
import com.restaurant.saborgourmet.service.MesaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/mesas")
public class MesaController {

    @Autowired
    private MesaService mesaService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("mesas", mesaService.listarTodas());
        return "mesas/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("mesa", new Mesa());
        model.addAttribute("estados", Mesa.EstadoMesa.values());
        return "mesas/formulario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Mesa mesa = mesaService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada"));
        model.addAttribute("mesa", mesa);
        model.addAttribute("estados", Mesa.EstadoMesa.values());
        return "mesas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Mesa mesa,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("estados", Mesa.EstadoMesa.values());
            return "mesas/formulario";
        }

        mesaService.guardar(mesa);
        redirectAttributes.addFlashAttribute("mensaje", "Mesa guardada exitosamente");
        return "redirect:/mesas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        mesaService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensaje", "Mesa eliminada exitosamente");
        return "redirect:/mesas";
    }

    @GetMapping("/cambiar-estado/{id}/{estado}")
    public String cambiarEstado(@PathVariable Long id, 
                               @PathVariable Mesa.EstadoMesa estado,
                               RedirectAttributes redirectAttributes) {
        mesaService.cambiarEstado(id, estado);
        redirectAttributes.addFlashAttribute("mensaje", "Estado de mesa actualizado");
        return "redirect:/mesas";
    }
}
