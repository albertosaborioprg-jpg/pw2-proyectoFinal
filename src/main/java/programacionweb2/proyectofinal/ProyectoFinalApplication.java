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



/**
 * Clase principal de la aplicación SportShop.
 *
 * Esta clase inicia Spring Boot, registra configuraciones web
 * personalizadas y define componentes globales utilizados por
 * la aplicación, como controladores de vistas e interceptores.
 *
 * Además, implementa {@link WebMvcConfigurer} para personalizar
 * el comportamiento de Spring MVC.
 */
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

    /**
     * Punto de entrada de la aplicación.
     *
     * Inicia Spring Boot, crea el contexto de la aplicación,
     * registra los componentes configurados y arranca el
     * servidor web embebido.
     *
     * @param args argumentos recibidos desde la línea de comandos.
     */
    public static void main(String[] args) {
        SpringApplication.run(ProyectoFinalApplication.class, args);
    }


    /**
     * Registra rutas que únicamente muestran una vista Thymeleaf,
     * sin necesidad de implementar un controlador específico.
     *
     * En este caso, la URL raíz ("/") se asocia con la vista
     * {@code logIn}.
     *
     * @param registry registro utilizado por Spring MVC para
     *                 asociar URLs con vistas.
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("logIn");
    }

    /**
     * Registra los interceptores que se ejecutarán durante el
     * procesamiento de las peticiones HTTP.
     *
     * En este caso, añade el interceptor {@link TimingInterceptor}
     * para medir y registrar el tiempo de ejecución de cada solicitud.
     *
     * @param registry registro utilizado por Spring MVC para administrar
     *                 los interceptores de la aplicación.
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(timingInterceptor)
                .addPathPatterns("/**"); // Aplica el interceptor a todas las rutas
    }

}
