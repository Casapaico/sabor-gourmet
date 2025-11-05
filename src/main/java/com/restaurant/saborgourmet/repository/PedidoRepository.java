package com.restaurant.saborgourmet.repository;

import com.restaurant.saborgourmet.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByEstado(Pedido.EstadoPedido estado);
    List<Pedido> findByMesa_IdMesa(Long idMesa);
}
