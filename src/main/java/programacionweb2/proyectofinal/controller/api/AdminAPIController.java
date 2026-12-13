package programacionweb2.proyectofinal.controller.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import programacionweb2.proyectofinal.data.Order;
import programacionweb2.proyectofinal.service.OrderService;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/orders")
public class AdminAPIController {

    private final OrderService orderService;

    public AdminAPIController(OrderService orderService){
        this.orderService = orderService;
    }

    /**
     * Busca una orden en la base de datos utilizando su identificador.
     * Si la orden existe, se devuelve junto con un código HTTP 200.
     * En caso contrario, se devuelve un código HTTP 404 indicando
     * que el recurso solicitado no fue encontrado.
     *
     * @param id identificador de la orden.
     * @return ResponseEntity que contiene la orden encontrada o una
     *         respuesta de recurso no encontrado.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id){
        Optional<Order> orderOpt = orderService.getOrderById(id);
    return orderOpt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());}

    @PatchMapping("/{id}")
    public Order updateOrder(@PathVariable Long id, @RequestBody Order order) {
        return orderService.updateOrderFields(id, order);
    }
}
