package programacionweb2.proyectofinal.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import programacionweb2.proyectofinal.data.Cart;
import programacionweb2.proyectofinal.dto.CartItemDTO;
import programacionweb2.proyectofinal.dto.CartSummaryDTO;
import programacionweb2.proyectofinal.repository.CartRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository){
        this.cartRepository = cartRepository;
    }

    public void addProductToCart(Long userId, Long productId, Integer newQuantity){

        Optional<Cart> existingCartItem = cartRepository.findByUserIdAndProductId(userId, productId);

            if (existingCartItem.isPresent()) {
                Cart cart = existingCartItem.get();
                cart.setQuantity(newQuantity);
                cartRepository.save(cart);

            } else {

                Cart newCart = new Cart();
                newCart.setUserId(userId);
                newCart.setProductId(productId);
                newCart.setQuantity(newQuantity);
                newCart.setAddedAt(LocalDateTime.now());

                cartRepository.save(newCart);
            }

    }

    public boolean userHasItemsInCart(Long userId) {
        return cartRepository.existsByUserId(userId);
    }

    public List<CartItemDTO> getCartDetailsForUser(Long userId) {
        return cartRepository.findCartDetailsByUserId(userId);
    }

    public double calculateCartTotal(List<CartItemDTO> cartItems) {
        double total = 0.0;
        for (CartItemDTO item : cartItems) {
            total += item.price() * item.quantity();
        }
        return total;
    }

    public CartSummaryDTO getCartSummary(Long userId) {

        List<CartItemDTO> items = getCartDetailsForUser(userId);
        double total = calculateCartTotal(items);
        return new CartSummaryDTO( items, total);
    }


    public void removeProductFromCart(Long productId, Long userId){
        cartRepository.deleteByProductIdAndUserId(productId, userId);
    }

}
