package programacionweb2.proyectofinal.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import programacionweb2.proyectofinal.data.Order;
import programacionweb2.proyectofinal.dto.OrderHistoryRowDTO;

import java.util.List;

@Repository
public interface OrderRepository extends CrudRepository<Order, Long> {

    /**
     * Obtiene el historial de pedidos de un usuario junto con los
     * productos asociados a cada pedido.
     *
     * @param userId identificador del usuario.
     * @return lista de registros que contienen información del pedido
     *         y de los productos incluidos en él.
     */
    @Query("""
        SELECT
            o.id AS order_id,
            o.status,
            o.shipping_address,
            o.created_at,
            p.id AS product_id,
            p.name AS product_name,
            p.thumbnail_url,
            od.quantity,
            od.unit_price
        FROM orders o
        JOIN order_details od
            ON od.order_id = o.id
        JOIN products p
            ON p.id = od.product_id
        WHERE o.user_id = :userId
        ORDER BY o.created_at DESC
    """)
    List<OrderHistoryRowDTO> findOrdersByUserId(Long userId);

}
