package programacionweb2.proyectofinal.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import programacionweb2.proyectofinal.data.User;
import programacionweb2.proyectofinal.service.ProductService;

@Controller
public class UserHomeController {

    private final ProductService productService;

    public UserHomeController(ProductService productService){
        this.productService=productService;
    }

    @GetMapping("user/home")
    public String showUserHome(@AuthenticationPrincipal User user, Model model){
        model.addAttribute("user", user);
        model.addAttribute("products", productService.getAllProducts());
        return "userhome";
    }
}
