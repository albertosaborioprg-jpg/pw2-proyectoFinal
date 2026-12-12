package programacionweb2.proyectofinal.service.external.dto;

import java.math.BigDecimal;

public record OrderItemDTO(

        Long productId,

        String productName,

        String thumbnailUrl,

        Integer quantity,

        BigDecimal unitPrice

) {
}
