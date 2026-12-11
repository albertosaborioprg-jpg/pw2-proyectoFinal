package programacionweb2.proyectofinal.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import programacionweb2.proyectofinal.data.Cart;
import programacionweb2.proyectofinal.data.User;
import programacionweb2.proyectofinal.service.CartService;

import java.util.List;
import java.util.Map;

@Controller
public class UserCartController {

    private final CartService cartService;

    public UserCartController(CartService cartService){
        this.cartService=cartService;
    }

    @GetMapping("user/cart")
    public String showUserCart(@AuthenticationPrincipal User user, Model model){

        List<Cart.CartItemDTO> cartItems = cartService.getCartDetailsForUser(user.getId());
        double total = cartService.calculateCartTotal(cartItems);

        model.addAttribute("hasCartItems", cartService.userHasItemsInCart(user.getId()));
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
        model.addAttribute("user", user);

        return "usercart";
    }

    @PostMapping("/cart/add")
    public String addToCart (@RequestParam("productId") Long productId,
                             @RequestParam("quantity") Integer quantity,
                             @AuthenticationPrincipal User user){

        cartService.addProductToCart(user.getId(), productId, quantity);
        return "redirect:/user/home";
    }

    @PostMapping("/cart/delete")
    public String removeProduct (@RequestParam("productId") Long productId,
                             @AuthenticationPrincipal User user){

        cartService.removeProductFromCart(productId, user.getId());
        return "redirect:/user/cart";
    }
}
