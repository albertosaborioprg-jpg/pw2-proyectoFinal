package programacionweb2.proyectofinal.interceptor;

import jakarta.servlet.http.HttpServletRequest;
// Representa la petición que envía el navegador al servidor.
// Spring recibe una petición HTTP y la guarda en un objeto HttpServletRequest.
//Desde ahí puedes obtener cosas como el instante de inicio

import jakarta.servlet.http.HttpServletResponse;
// Representa la respuesta que el servidor enviará al navegador. Ejemplo: 200 OK
// Desde este objeto se puede modificar la respuesta antes de enviarla. response.setStatus(404);

import lombok.extern.slf4j.Slf4j;
// Lombok: Genera automáticamente una variable llamada log
// log.info("Mensaje");

import org.springframework.stereotype.Component;
//Le indica a Spring cuando una clase es un componente gestionado por Spring, para que cuando inicie la aplicacion
// Spring pueda inyectar los metodos a la clase donde se indique
// Sin @Component, Spring no la encontraría y no podría inyectarla.

import org.springframework.web.servlet.HandlerInterceptor;
// Es la interfaz que convierte la clase en un interceptor.
// Gracias a ella Spring sabe que tu clase tiene métodos especiales como: preHandle() y afterCompletion()
// Sin esta interfaz, Spring trataría la clase como una clase normal y no como un interceptor.

//La idea general es que HandlerInterceptor le permite interceptar las peticiones,
// HttpServletRequest guarda el tiempo de inicio, @Slf4j escribe el resultado en los logs y
// @Component hace que Spring pueda utilizar automáticamente el interceptor.

@Slf4j
@Component // "Crea un objeto de esta clase y adminístralo."
// Gracias a esto luego puedes inyectarlo en: ProyectoFinalApplication sin hacer: new TimingInterceptor()

public class TimingInterceptor implements HandlerInterceptor {
    // Al implementar Handler Interceptor decimos "Quiero ejecutar código antes y después de las peticiones web."
    // Esta clase es un interceptor cuyo único trabajo es medir cuánto tarda Spring en ejecutar una petición.

    private static final String ATTR_START_TIME = "handlerStartTimeNanos";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // Este metodo se ejecuta antes del controlador.

        long start = System.nanoTime();
        request.setAttribute(ATTR_START_TIME, start);
        // Es como pegar una nota adhesiva que viajará junto con la petición.

        return true; // significa: "La petición puede continuar."
        // Spring ejecuta el controlador
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // Cuando odo termino: Spring vuelve a llamar al interceptor. Ahora ya existe una respuesta y el controlador terminó.

        Object attr = request.getAttribute(ATTR_START_TIME);
        if (attr instanceof Long) {
            long start = (Long) attr;
            long end = System.nanoTime();
            double seconds = (end - start) / 1_000_000_000.0;

            log.info("Handler {} executed in {} seconds", handler.toString(), String.format("%.4f", seconds));
        }
    }
}

//Proceso

//Guarda la hora de inicio.
//Deja que Spring ejecute el controlador.
//Guarda la hora de fin.
//Calcula la diferencia.
//La escribe en los logs.
