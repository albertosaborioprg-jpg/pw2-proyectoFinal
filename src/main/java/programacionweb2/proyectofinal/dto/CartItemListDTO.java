package programacionweb2.proyectofinal.dto;

import java.util.List;


public record CartItemListDTO(
        List<CartItem> items
) {

    /**
     * Calcula el precio total del carrito sumando el subtotal
     * de cada producto contenido en la lista.
     *
     * @return precio total del carrito.
     */
    public double total() {
        return items.stream()
                .mapToDouble(CartItem::total)
                .sum();
    }
}
