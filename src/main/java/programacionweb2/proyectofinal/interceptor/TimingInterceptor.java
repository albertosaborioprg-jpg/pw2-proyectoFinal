package programacionweb2.proyectofinal.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


/**
 * Interceptor encargado de medir el tiempo de ejecución de las peticiones HTTP.
 *
 * Antes de que la solicitud llegue al controlador, registra el instante
 * de inicio. Una vez que la petición ha finalizado completamente, calcula
 * el tiempo transcurrido y lo registra en los logs de la aplicación.
 *
 * Este interceptor es administrado por Spring gracias a la anotación
 * {@code @Component} y se ejecuta para todas las rutas que hayan sido
 * configuradas para utilizarlo.
 */
@Slf4j
@Component

public class TimingInterceptor implements HandlerInterceptor {

    private static final String ATTR_START_TIME = "handlerStartTimeNanos";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        long start = System.nanoTime();
        request.setAttribute(ATTR_START_TIME, start);
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        Object attr = request.getAttribute(ATTR_START_TIME);
        if (attr instanceof Long) {
            long start = (Long) attr;
            long end = System.nanoTime();
            double seconds = (end - start) / 1_000_000_000.0;
            log.info("Handler {} executed in {} seconds", handler.toString(), String.format("%.4f", seconds));
        }
    }
}


