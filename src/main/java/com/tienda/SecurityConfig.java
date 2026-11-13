package com.tienda;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    //Las rutas del sitio web y sus roles de acceso.

    //Rutas públicas
    public static final String[] PUBLIC_URLS = {
        "/", "/index", "/consultas/**", "/carrito/**", "/registro/**",
        "/login", "/acceso_denegado", "/fav/**", "/js/**", "/css/**", "/webjars/**"
    };

    //Rutas del rol USUARIO -autenticada-
    public static final String[] USUARIO_URLS = {
        "/facturar/carrito"
    };

    //Rutas del rol VENDEDOR o ADMIN
    public static final String[] VENDEDOR_OR_ADMIN_URLS = {
        "/categoria/listado", "/producto/listado", "/usuario/listado"
    };

    //Rutas del rol ADMIN
    public static final String[] ADMIN_URLS = {
        "/categoria/**", "/producto/**", "/usuario/**", "/admin/**"
    };

    //Se define el los niveles de autorización y autenticación...
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(request -> request
                .requestMatchers(PUBLIC_URLS).permitAll()
                .requestMatchers(USUARIO_URLS).hasRole("USUARIO")
                .requestMatchers(VENDEDOR_OR_ADMIN_URLS).hasAnyRole("VENDEDOR", "ADMIN")
                .requestMatchers(ADMIN_URLS).hasRole("ADMIN")
                .anyRequest().authenticated()
        ).formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error=true")
                .permitAll()
        ).logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
        ).exceptionHandling(exceptions -> exceptions
                .accessDeniedPage("/acceso_denegado")
        ).sessionManagement(session -> session
                .maximumSessions(1)
                .maxSessionsPreventsLogin(false)
        );
        return http.build();
    }

    //Se crea un método para poder encriptar textos/claves
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //Este método crea 3 usuario con 3 roles en memoria
    @Bean
    public UserDetailsService users(PasswordEncoder passwordEncoder) {
        UserDetails usuario1 = User.builder().username("juan")
                .password(passwordEncoder.encode("123"))
                .roles("ADMIN")
                .build();
        UserDetails usuario2 = User.builder().username("rebeca")
                .password(passwordEncoder.encode("456"))
                .roles("VENDEDOR")
                .build();
        UserDetails usuario3 = User.builder().username("pedro")
                .password(passwordEncoder.encode("789"))
                .roles("USUARIO")
                .build();
        return new InMemoryUserDetailsManager(usuario1, usuario2, usuario3);
    }
}
