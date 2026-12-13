package programacionweb2.proyectofinal.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import programacionweb2.proyectofinal.data.User;
import programacionweb2.proyectofinal.service.UserService;



/**
 * Clase de configuración de seguridad de la aplicación.
 *
 * Define los componentes necesarios para la autenticación y autorización
 * de usuarios mediante Spring Security.
 *
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {


    /**
     * Crea el codificador de contraseñas utilizado por la aplicación.
     *
     * Se utiliza BCrypt para almacenar las contraseñas de forma segura,
     * evitando que sean guardadas en texto plano en la base de datos.
     *
     * @return instancia de BCryptPasswordEncoder.
     */
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    /**
     * Crea el UserDetailsService utilizado por Spring Security para
     * localizar usuarios durante la autenticación.
     *
     * @param userService servicio de usuarios.
     * @return instancia de UserDetailsService.
     */
    @Bean
    public UserDetailsService userDetailsService(UserService userService) {
        return username -> {
            User user = userService.authenticate(username)
                    .orElseThrow(() ->
                            new UsernameNotFoundException("User not found"));
            return user;
        };

    }


    /**
     * Configura las reglas de autenticación y autorización de la aplicación,
     * incluyendo login, logout, acceso público y rutas protegidas por roles.
     *
     * @param httpSec configuración de seguridad HTTP de Spring Security.
     * @return cadena de filtros de seguridad configurada.
     * @throws Exception si ocurre un error durante la configuración.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSec) {
        httpSec
                .csrf(
                        csrf -> csrf.ignoringRequestMatchers("/api/**")
                )
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/api/**", "/", "/css/**", "/js/**", "/imagenes/**").permitAll()
                        .requestMatchers("/admin/**" ).hasRole("ADMIN")
                        .anyRequest().hasAnyRole("REGULAR", "ADMIN")
                )
                .formLogin(form -> form
                        .loginPage("/") // formulario de login está aqui
                        .loginProcessingUrl("/login") // Spring intercepta esa petición para procesar login <form action="/login" method="post">
                        .defaultSuccessUrl("/user/home", false)
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                );
        return httpSec.build();
    }
}
