package com.restaurant.saborgourmet.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bitacora {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBitacora;
    
    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;
    
    @Column(nullable = false, length = 200)
    private String accion;
    
    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;
    
    @Column(length = 100)
    private String tabla;
    
    @Column(length = 20)
    private String operacion;
    
    @Column(length = 500)
    private String detalle;
    
    @PrePersist
    protected void onCreate() {
        fechaHora = LocalDateTime.now();
    }
}
