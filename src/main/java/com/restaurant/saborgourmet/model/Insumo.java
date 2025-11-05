package com.restaurant.saborgourmet.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "insumos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Insumo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInsumo;
    
    @Column(nullable = false, length = 100)
    private String nombre;
    
    @Column(nullable = false, length = 20)
    private String unidadMedida;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal stock = BigDecimal.ZERO;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal stockMinimo;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioCompra;
    
    @Column(nullable = false)
    private Boolean estado = true;
}
