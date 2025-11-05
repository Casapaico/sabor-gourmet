package com.restaurant.saborgourmet.service;

import com.restaurant.saborgourmet.model.DetallePedido;
import com.restaurant.saborgourmet.model.Mesa;
import com.restaurant.saborgourmet.model.Pedido;
import com.restaurant.saborgourmet.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private MesaService mesaService;

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public List<Pedido> listarPorEstado(Pedido.EstadoPedido estado) {
        return pedidoRepository.findByEstado(estado);
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    public Pedido guardar(Pedido pedido) {
        // Calcular subtotales
        for (DetallePedido detalle : pedido.getDetalles()) {
            BigDecimal precio = detalle.getPlato().getPrecio();
            BigDecimal cantidad = BigDecimal.valueOf(detalle.getCantidad());
            detalle.setSubtotal(precio.multiply(cantidad));
            detalle.setPedido(pedido);
        }

        // Cambiar estado de la mesa a OCUPADA
        if (pedido.getMesa() != null) {
            mesaService.cambiarEstado(pedido.getMesa().getIdMesa(), Mesa.EstadoMesa.OCUPADA);
        }

        return pedidoRepository.save(pedido);
    }

    public Pedido cambiarEstado(Long id, Pedido.EstadoPedido nuevoEstado) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        pedido.setEstado(nuevoEstado);

        // Si el pedido se cierra, liberar la mesa
        if (nuevoEstado == Pedido.EstadoPedido.CERRADO && pedido.getMesa() != null) {
            mesaService.cambiarEstado(pedido.getMesa().getIdMesa(), Mesa.EstadoMesa.DISPONIBLE);
        }

        return pedidoRepository.save(pedido);
    }

    public BigDecimal calcularTotalPedido(Long idPedido) {
        Pedido pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        
        return pedido.getDetalles().stream()
                .map(DetallePedido::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
