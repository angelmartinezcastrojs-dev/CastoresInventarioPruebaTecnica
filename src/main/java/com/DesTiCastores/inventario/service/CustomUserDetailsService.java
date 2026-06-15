package com.DesTiCastores.inventario.service;

import com.DesTiCastores.inventario.model.Usuario;
import com.DesTiCastores.inventario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException("No pudimos encontrar a ningún usuario registrado con el correo: " + correo));

        return org.springframework.security.core.userdetails.User.builder()
                .username(usuario.getCorreo())
                .password(usuario.getContrasena())
                .roles(usuario.getRol().getNombreRol())
                // Si el estatus en base de datos es 0, lo marcamos como deshabilitado en Spring Security
                // para que no pueda loguearse aunque su contraseña sea correcta.
                .disabled(usuario.getEstatus() == 0)
                .build();
    }
}
