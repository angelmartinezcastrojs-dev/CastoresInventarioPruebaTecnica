package com.DesTiCastores.inventario.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Productos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProducto;

    @Column(length = 45)
    private String nombreProducto;

    @Column(length = 45)
    private String descripcion;

    @Column()
    private Integer cantidad = 0;
    @Column()
    private Integer estatus = 1;


}
