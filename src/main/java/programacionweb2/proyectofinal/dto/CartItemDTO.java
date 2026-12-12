package programacionweb2.proyectofinal.dto;

public record CartItemDTO(
        Long productId,
        String productName,
        String imageUrl,
        Double price,
        Integer quantity
) {
}
