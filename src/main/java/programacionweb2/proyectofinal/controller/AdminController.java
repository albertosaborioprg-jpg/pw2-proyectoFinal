package programacionweb2.proyectofinal.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")   // Defensa en profundidad
public class AdminController {

    @GetMapping("/orders")
    public String showAllOrders() {
        return "admindash";
    }

}