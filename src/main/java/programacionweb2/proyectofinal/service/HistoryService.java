package programacionweb2.proyectofinal.service;

import org.springframework.stereotype.Service;
import programacionweb2.proyectofinal.data.Order;
import programacionweb2.proyectofinal.exception.OrderNotFoundException;
import programacionweb2.proyectofinal.repository.OrderRepository;
import programacionweb2.proyectofinal.dto.OrderDTO;
import programacionweb2.proyectofinal.dto.OrderHistoryRowDTO;
import programacionweb2.proyectofinal.dto.OrderItemDTO;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class HistoryService {

    private final OrderRepository orderRepository;

    public HistoryService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderDTO> getHistory(Long userId) {

        List<OrderHistoryRowDTO> rows = orderRepository.findHistoryByUserId(userId);

        Map<Long, OrderDTO> orders = new LinkedHashMap<>();

        for (OrderHistoryRowDTO row : rows) {

            OrderDTO order = orders.computeIfAbsent(
                    row.orderId(),
                    id -> {
                        OrderDTO dto = new OrderDTO();
                        dto.setOrderId(row.orderId());
                        dto.setStatus(row.status());
                        dto.setShippingAddress(row.shippingAddress());
                        dto.setCreatedAt(row.createdAt());
                        return dto;
                    }
            );

            order.getItems().add(
                    new OrderItemDTO(
                            row.productId(),
                            row.productName(),
                            row.thumbnailUrl(),
                            row.quantity(),
                            row.unitPrice()
                    )
            );
        }

        return new ArrayList<>(orders.values());
    }

    public OrderDTO getOrderById(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        OrderDTO dto = new OrderDTO();

        dto.setOrderId(order.getId());
        dto.setStatus(order.getStatus().name());

        return dto;
    }

    public void updateOrderStatus(
            Long orderId,
            Order.Status status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException(orderId));

        order.setStatus(status);

        orderRepository.save(order);
    }
}