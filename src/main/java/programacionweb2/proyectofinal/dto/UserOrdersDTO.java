package programacionweb2.proyectofinal.dto;

import java.util.List;

public record UserOrdersDTO(
        Long userId,
        String fullName,
        String initials,
        String email,
        List<OrderDTO> orders
) {
}
