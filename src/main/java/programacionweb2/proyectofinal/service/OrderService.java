package programacionweb2.proyectofinal.service;

import org.springframework.stereotype.Service;
import programacionweb2.proyectofinal.data.Order;
import programacionweb2.proyectofinal.dto.OrderDTO;
import programacionweb2.proyectofinal.repository.OrderRepository;
import programacionweb2.proyectofinal.dto.OrderHistoryRowDTO;
import programacionweb2.proyectofinal.dto.OrderItemDTO;

import java.util.*;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    /**
     * Obtiene el historial de pedidos de un usuario y agrupa los productos
     * pertenecientes a cada pedido.
     *
     * La consulta devuelve una fila por producto. Este método transforma
     * dichos registros en una lista de pedidos, donde cada OrderDTO contiene
     * la información del pedido y la colección de productos asociados.
     *
     * @param userId identificador del usuario.
     * @return lista de pedidos del usuario con sus respectivos productos.
     */
    public List<OrderDTO> getOrders(Long userId) {

        List<OrderHistoryRowDTO> rows = orderRepository.findOrdersByUserId(userId);
        Map<Long, OrderDTO> orders = new LinkedHashMap<>(); //orders = {}

        for (OrderHistoryRowDTO row : rows) {

            OrderDTO order = orders.computeIfAbsent(row.orderId(), //¿Existe el pedido orderId() dentro de orders?
                    id -> { //NO existe aun OrderDTO con ese id: Ejecuta este bloque, de lo contrario saltalo
                        OrderDTO dto = new OrderDTO();
                        dto.setOrderId(row.orderId());
                        dto.setStatus(row.status());
                        dto.setShippingAddress(row.shippingAddress());
                        dto.setCreatedAt(row.createdAt());
                        return dto;
                    }
            );
            order.getItems().add( // Se llena lista de items de OrderDTO
                    new OrderItemDTO(
                            row.productId(),
                            row.productName(),
                            row.thumbnailUrl(),
                            row.quantity(),
                            row.unitPrice()
                    )
            );
        } //Finaliza el for
        return new ArrayList<>(orders.values());
    }

    public Optional<Order> getOrderById(Long id){
        if (id == null || id < 0){
            return Optional.empty();
        }
        return orderRepository.findById(id);
    }

    public Order updateOrderFields(Long id, Order updateOrder) {
        return orderRepository.findById(id)
                .map(existingOrder -> {
                    if (updateOrder.getStatus() != null) {
                        existingOrder.setStatus(updateOrder.getStatus());
                    }
                    if (updateOrder.getShippingAddress() != null) {
                        existingOrder.setShippingAddress(updateOrder.getShippingAddress());
                    }
                    return orderRepository.save(existingOrder);
                })
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

   }
