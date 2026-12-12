package programacionweb2.proyectofinal.dto;

import java.util.List;

public record CartSummaryDTO(
        List<CartItemDTO> items,
        double total
) {
}
