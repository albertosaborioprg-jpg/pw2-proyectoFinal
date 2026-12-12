package programacionweb2.proyectofinal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import programacionweb2.proyectofinal.data.Order;
import programacionweb2.proyectofinal.dto.OrderDTO;
import programacionweb2.proyectofinal.service.HistoryService;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")   // Defensa en profundidad
public class AdminController {

    private final HistoryService historyService;

    public AdminController(HistoryService historyService){
        this.historyService = historyService;
    }

    @GetMapping("/orders")
    public String showAllOrders() {
        return "admindash";
    }

    @GetMapping("/api/orders/{orderId}")
    @ResponseBody
    public OrderDTO getOrder(@PathVariable Long orderId) {
        return historyService.getOrderById(orderId);
    }

    @PatchMapping("/api/orders/{orderId}/status")
    @ResponseBody
    public ResponseEntity<Void> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestParam Order.Status status) {

        historyService.updateOrderStatus(orderId, status);

        return ResponseEntity.ok().build();
    }
}