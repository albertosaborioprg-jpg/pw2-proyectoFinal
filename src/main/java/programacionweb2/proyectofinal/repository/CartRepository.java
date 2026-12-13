package programacionweb2.proyectofinal.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import programacionweb2.proyectofinal.data.Cart;
import programacionweb2.proyectofinal.dto.CartItem;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends CrudRepository<Cart, Long> {

    Optional<Cart> findByUserIdAndProductId(Long userId, Long productId);

    boolean existsByUserId(Long userId);


    /**
     * Obtiene el detalle de los productos contenidos en el carrito de un usuario.
     *
     * Realiza un JOIN entre las tablas cart y products para recuperar la
     * información de cada producto, incluyendo identificador, nombre,
     * imagen, precio y cantidad seleccionada.
     *
     * @param userId identificador del usuario propietario del carrito.
     * @return lista de elementos del carrito representados mediante CartItemDTO.
     */
    @Query("""
    SELECT p.id AS product_id, 
           p.name AS product_name, 
           p.thumbnail_url AS image_url, 
           c.quantity AS quantity, 
           p.price AS price 
    FROM cart c 
    JOIN products p ON c.product_id = p.id 
    WHERE c.user_id = :userId
    """)
    List<CartItem> findCartDetailsByUserId(Long userId);

    void deleteByProductIdAndUserId(Long productId, Long userId);

    void deleteByUserId(Long userId);

    List<Cart> findByUserId(Long userId);


}
