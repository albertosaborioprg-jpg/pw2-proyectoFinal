package programacionweb2.proyectofinal.dto;

import java.math.BigDecimal;

public record OrderItemDTO(
        Long productId,
        String productName,
        String thumbnailUrl,
        Integer quantity,
        BigDecimal unitPrice

) {
    public BigDecimal total() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
