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

//Esta clase contiene configuración para la aplicación
//Crea 3 Beans y Spring los guarda en su contenedor interno

// EnableMethodSecurity: Permite usar anotaciones como: @PreAuthorize("hasRole('ADMIN')")
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    //UserDetailsService: interfaz de Spring. Busca usuario por username durante el login
    // Al recibir el formulario de login Spring Security llama a UserDetailsService
    //Busca usuario y contraseña usando passwordEncoder
    @Bean
    public UserDetailsService userDetailsService(UserService userService) {
        return username -> {
            User user = userService.authenticate(username)
                    .orElseThrow(() ->
                            new UsernameNotFoundException("User not found"));
            return user;
        };

    }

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
