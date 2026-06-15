package com.DesTiCastores.inventario.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // TODO: A futuro, si la app móvil necesita consumir esta API, hay que revisar si separamos la config para soportar JWT y deshabilitar CSRF. Por ahora sesiones clásicas bastan.
        http
                .authorizeHttpRequests(auth -> auth
                        // Permitimos css/js libremente para que la pantalla de login no pierda estilos si el usuario no ha iniciado sesión
                        .requestMatchers("/login", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/historial/**").hasRole("ADMIN")
                        .requestMatchers("/inventario/agregar", "/inventario/entrada", "/inventario/cambiar-estatus").hasRole("ADMIN")
                        .requestMatchers("/movimientos/**").hasRole("ALMACENISTA")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                        .usernameParameter("correo")
                        .passwordParameter("contrasena")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
