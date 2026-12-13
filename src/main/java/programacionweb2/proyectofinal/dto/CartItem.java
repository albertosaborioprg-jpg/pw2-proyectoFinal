package programacionweb2.proyectofinal.dto;

public record CartItem(
        Long productId,
        String productName,
        String imageUrl,
        Double price,
        Integer quantity
) {

    public double total() {
        return price * quantity;
    }
}
