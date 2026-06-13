package com.DesTiCastores.inventario.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUsuarios;

    @Column(length = 100)
    private String nombre;

    @Column(length = 50)
    private String correo;

    @Column(length = 25)
    private String contrasena;

    private Integer estatus;

    @ManyToOne
    @JoinColumn(name = "idRol")
    private Rol rol;
}
