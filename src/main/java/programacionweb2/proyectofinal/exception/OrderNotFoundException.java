package programacionweb2.proyectofinal.exception;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long orderId) {
        super("No existe el pedido con ID: " + orderId);
    }
    }

