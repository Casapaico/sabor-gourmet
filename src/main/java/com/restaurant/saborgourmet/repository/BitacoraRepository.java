package com.restaurant.saborgourmet.repository;

import com.restaurant.saborgourmet.model.Bitacora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BitacoraRepository extends JpaRepository<Bitacora, Long> {
    List<Bitacora> findByTablaOrderByFechaHoraDesc(String tabla);
    List<Bitacora> findTop50ByOrderByFechaHoraDesc();
}
