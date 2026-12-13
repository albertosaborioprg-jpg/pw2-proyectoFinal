package programacionweb2.proyectofinal.dto;

import java.util.List;

//Un record es una forma simplificada de crear una clase cuyo propósito principal es almacenar datos.
//Con un record, Java genera automáticamente:
//Los atributos.
//El constructor.
//Los getters.
//equals().
//hashCode().
//toString().


// DTO: Data transfer Object
//CartSummaryDTO: Representa un resumen completo del carrito de compras.
public record CartItemListDTO(
        List<CartItem> items
) {

    /**
     * Calcula el precio total del carrito/pedido sumando el subtotal
     * de cada producto contenido en la lista.
     *
     * @return precio total del carrito/pedido.
     */
    public double total() {
        return items.stream()
                .mapToDouble(CartItem::total)
                .sum();
    }
}
