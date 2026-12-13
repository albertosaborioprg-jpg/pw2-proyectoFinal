package programacionweb2.proyectofinal.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import programacionweb2.proyectofinal.data.Cart;
import programacionweb2.proyectofinal.dto.CartItem;
import programacionweb2.proyectofinal.dto.CartItemListDTO;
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

    public CartItemListDTO getCartSummary(Long userId) {
        List<CartItem> items = getCartDetailsForUser(userId);
        return new CartItemListDTO( items);
    }

    public List<CartItem> getCartDetailsForUser(Long userId) {
        return cartRepository.findCartDetailsByUserId(userId);
    }

    public void removeProductFromCart(Long productId, Long userId){
        cartRepository.deleteByProductIdAndUserId(productId, userId);
    }


    public boolean userHasItemsInCart(Long userId) {
        return cartRepository.existsByUserId(userId);
    }

}
