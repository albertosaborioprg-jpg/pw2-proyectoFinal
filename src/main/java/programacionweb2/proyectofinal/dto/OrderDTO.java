package programacionweb2.proyectofinal.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class OrderDTO {

    private Long orderId;
    private String status;
    private String shippingAddress;
    private LocalDateTime createdAt;
    private List<OrderItemDTO> items = new ArrayList<>();

    /**
     * Calcula el precio total del pedido sumando el subtotal
     * de todos los productos asociados.
     *
     * @return precio total del pedido.
     */
    public BigDecimal total() {
        return items.stream()
                .map(OrderItemDTO::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
