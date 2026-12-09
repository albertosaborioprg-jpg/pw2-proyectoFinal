package programacionweb2.proyectofinal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
// Sirve para registrar vistas (páginas HTML).
// Piensa en él como una agenda donde anotas: "Cuando alguien visite /, muestra logIn.html."

import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import programacionweb2.proyectofinal.interceptor.TimingInterceptor;
// Piensa en él como una lista de vigilantes que revisan las peticiones.
// Sirve para registrar interceptores.
// registry.addInterceptor(timingInterceptor);
// Indica: "Spring, usa este interceptor cuando lleguen peticiones."

@SpringBootApplication
// Le dice a Spring Boot: Esta es la clase principal de la aplicación. Empieza a buscar componentes, configuraciones,
// controladores y arranca el servidor
public class ProyectoFinalApplication implements WebMvcConfigurer {
// WebMvcConfigurer: posibilidad de modificar la configuración web de Spring
// Incluye metodos como:
    //addViewControllers()
    //addInterceptors()
    //addCorsMappings()

    private final TimingInterceptor timingInterceptor;

    public ProyectoFinalApplication( TimingInterceptor timingInterceptor) {
        this.timingInterceptor = timingInterceptor;
    }

    public static void main(String[] args) {
        SpringApplication.run(ProyectoFinalApplication.class, args);
        // SpringApplication.run()
        // Le dice a Spring:"Arranca la aplicación."
        //En ese momento Spring:
        //Busca componentes (@Component).
        //Busca controladores (@Controller).
        //Busca servicios (@Service).
        //Busca repositorios (@Repository).
        //Configura Spring Security.
        //Configura Thymeleaf.
        //Crea los objetos necesarios.
        //Inicia el servidor web embebido (Tomcat).
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Evita crear controlador. Es decir, se logra lo mismo pero con menos código.
        // Indica: "Cuando alguien visite estas URLs, muestra estas páginas HTML."

        //Que es registry : Es un objeto que Spring le entrega al método
        // addViewControllers() para registrar qué URL debe mostrar cada vista de Thymeleaf
        // sin necesidad de crear un controlador.

        registry.addViewController("/").setViewName("logIn");
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {


        registry.addInterceptor(timingInterceptor)
                .addPathPatterns("/**"); // Aplica el interceptor a todas las rutas

    }

}
