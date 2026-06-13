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
    @Column(name = "idUsuarios")
    private Integer idUsuario;

    @Column(length = 100)
    private String nombre;

    @Column(length = 50)
    private String correo;

    @Column(name = "contrasena", length = 255, nullable = false)
    private String contrasena;

    private Integer estatus;

    @ManyToOne
    @JoinColumn(name = "idRol")
    private Rol rol;
}
