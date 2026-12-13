package programacionweb2.proyectofinal.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import programacionweb2.proyectofinal.data.User;
import programacionweb2.proyectofinal.service.OrderService;

@Controller
public class UserOrderController {
    private final OrderService orderService;

    public UserOrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/user/order")
    public String history(@AuthenticationPrincipal User user,Model model) {
        model.addAttribute("orders",orderService.getOrders( user.getId()));
        return "userorder";
    }
}