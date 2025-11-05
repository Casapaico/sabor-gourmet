package com.restaurant.saborgourmet.controller;

import com.restaurant.saborgourmet.model.Pedido;
import com.restaurant.saborgourmet.service.ClienteService;
import com.restaurant.saborgourmet.service.MesaService;
import com.restaurant.saborgourmet.service.PedidoService;
import com.restaurant.saborgourmet.service.PlatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private MesaService mesaService;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private PlatoService platoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "pedidos/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("mesas", mesaService.listarDisponibles());
        model.addAttribute("clientes", clienteService.listarActivos());
        model.addAttribute("platos", platoService.listarActivos());
        return "pedidos/formulario";
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model) {
        Pedido pedido = pedidoService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        model.addAttribute("pedido", pedido);
        model.addAttribute("total", pedidoService.calcularTotalPedido(id));
        return "pedidos/ver";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Pedido pedido, RedirectAttributes redirectAttributes) {
        pedidoService.guardar(pedido);
        redirectAttributes.addFlashAttribute("mensaje", "Pedido guardado exitosamente");
        return "redirect:/pedidos";
    }

    @GetMapping("/cambiar-estado/{id}/{estado}")
    public String cambiarEstado(@PathVariable Long id,
                               @PathVariable Pedido.EstadoPedido estado,
                               RedirectAttributes redirectAttributes) {
        pedidoService.cambiarEstado(id, estado);
        redirectAttributes.addFlashAttribute("mensaje", "Estado del pedido actualizado");
        return "redirect:/pedidos";
    }

    @GetMapping("/cocina")
    public String verCocina(Model model) {
        model.addAttribute("pedidos", pedidoService.listarPorEstado(Pedido.EstadoPedido.EN_PREPARACION));
        return "pedidos/cocina";
    }
}
