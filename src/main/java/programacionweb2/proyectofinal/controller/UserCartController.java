package programacionweb2.proyectofinal.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import programacionweb2.proyectofinal.data.User;
import programacionweb2.proyectofinal.dto.CartSummaryDTO;
import programacionweb2.proyectofinal.exception.CheckOutException;
import programacionweb2.proyectofinal.service.CartService;
import programacionweb2.proyectofinal.service.CheckOutService;

@Controller
public class UserCartController {

    private final CartService cartService;
    private final CheckOutService checkOutService;

    public UserCartController(CartService cartService, CheckOutService checkOutService) {
        this.cartService = cartService;
        this.checkOutService = checkOutService;
    }

    @GetMapping("/user/cart")
    public String showUserCart(@AuthenticationPrincipal User user, Model model) {
        CartSummaryDTO cart = cartService.getCartSummary(user.getId());
        model.addAttribute("cartItems", cart.items());
        model.addAttribute("total", cart.total());
        return "usercart";
    }

    @PostMapping("/cart/add")
    public String addToCart(@RequestParam("productId") Long productId,
                            @RequestParam("quantity") Integer quantity,
                            @AuthenticationPrincipal User user) {
        cartService.addProductToCart(user.getId(), productId, quantity);
        return "redirect:/user/home";
    }

    @PostMapping("/cart/delete")
    public String removeProduct(@RequestParam("productId") Long productId,
                                @AuthenticationPrincipal User user) {
        cartService.removeProductFromCart(productId, user.getId());
        return "redirect:/user/cart";
    }

    @PostMapping("/cart/checkout")
    public String checkout(@AuthenticationPrincipal User user, RedirectAttributes redirectAttributes) {
        try {
            checkOutService.processCheckOut(user.getId(), user.getAddress());
            redirectAttributes.addFlashAttribute("success", "¡Pedido procesado con éxito!");
        } catch (CheckOutException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/user/cart";
    }
}
