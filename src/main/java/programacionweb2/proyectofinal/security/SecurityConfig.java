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


@Configuration
@EnableMethodSecurity
public class SecurityConfig { // En esta clase se escriben reglas de seguridad
    @Bean //Create ONE of these objects for the whole application and give it to whoever asks for it.
    // The object returned by this method should be stored in the Spring container
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
        // Metodo para codificar contraseñas
    }

    @Bean
    public UserDetailsService userDetailsService(UserService userService) {
        //  UserDetailsService: Indica que quiere utilizar la interface UserDetailsServic de Spring Security
        // Esa interface que Spring Security usa para encontrar usuario durante el log in
        return username -> {
            User user = userService.authenticate(username)
                    .orElseThrow(() ->
                            new UsernameNotFoundException("User not found"));

            System.out.println("Password from DB: " + user.getPassword());

            return user;
        };
        // Spring usa este metodo cuando busca usuarios para logIn
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSec) {
        httpSec
                .csrf(
                        csrf -> csrf.ignoringRequestMatchers("/api/**", "/admin/api/**")
                )
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/api/**", "/admin/api/**", "/", "/css/**", "/js/**", "/imagenes/**").permitAll()
                        .requestMatchers("/admin/**" ).hasRole("ADMIN")
                        .anyRequest().hasAnyRole("REGULAR", "ADMIN")
                )
                .formLogin(form -> form
                        .loginPage("/")
                        .loginProcessingUrl("/login")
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
