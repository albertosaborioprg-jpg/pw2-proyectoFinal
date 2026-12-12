package programacionweb2.proyectofinal.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import programacionweb2.proyectofinal.data.User;
import programacionweb2.proyectofinal.service.CartService;

@ControllerAdvice(
        assignableTypes = {
                UserHomeController.class,
                UserCartController.class,
                UserHistoryController.class,
                AdminController.class
        }
)
public class GlobalControllerAdvice {

    private final CartService cartService;

    public GlobalControllerAdvice(CartService cartService) {
        this.cartService = cartService;
    }

    @ModelAttribute
    public void addCommonAttributes( Model model, @AuthenticationPrincipal User user) {

        if (user != null) {
            model.addAttribute(
                    "user",
                    user);

            model.addAttribute(
                    "hasCartItems",
                    cartService.userHasItemsInCart(
                            user.getId()));
        }
    }
}
