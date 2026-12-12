package programacionweb2.proyectofinal.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderHistoryRowDTO(
        Long orderId,

        String status,

        String shippingAddress,

        LocalDateTime createdAt,

        Long productId,

        String productName,

        String thumbnailUrl,

        Integer quantity,

        BigDecimal unitPrice
) {
}
